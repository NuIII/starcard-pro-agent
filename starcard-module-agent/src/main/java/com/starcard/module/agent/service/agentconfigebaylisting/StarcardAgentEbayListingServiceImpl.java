package com.starcard.module.agent.service.agentconfigebaylisting;

import cn.hutool.core.util.StrUtil;
import com.starcard.module.agent.dal.dataobject.agentcardpricelisting.StarcardAgentCardPriceListingDO;
import com.starcard.module.agent.enums.AgentCardSourceTypeEnum;
import com.starcard.module.agent.framework.ebaylisting.core.client.EbayListingClient;
import com.starcard.module.agent.framework.ebaylisting.core.dto.EbayListingItemDTO;
import com.starcard.module.agent.framework.ebaylisting.core.dto.EbayListingSearchRespDTO;
import com.starcard.module.agent.service.agentcardpricelisting.StarcardAgentCardPriceListingService;
import com.starcard.module.agent.service.agentcardparse.AgentCardParseHelper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;

/**
 * eBay Listing 配置 Service 实现类
 *
 * @author 星卡
 */
@Service
@Validated
@Slf4j
public class StarcardAgentEbayListingServiceImpl implements StarcardAgentEbayListingService {

    @Resource
    private StarcardAgentEbayListingConfigService ebayListingConfigService;
    @Resource
    private AgentCardParseHelper cardParseHelper;
    @Resource
    private StarcardAgentCardPriceListingService starcardAgentCardPriceListingService;
    @Resource(name = "asyncExecutor")
    private ThreadPoolTaskExecutor asyncExecutor;


    @Override
    public EbayListingSearchRespDTO search(Long id, String keyword) {
        EbayListingClient ebayListingClient = ebayListingConfigService.getMasterEbayListingClient();
        if (id != null) {
            ebayListingClient = ebayListingConfigService.getEbayListingClient(id);
        }
        EbayListingSearchRespDTO respDTO = ebayListingClient.search(keyword);
        asyncExecutor.execute(() -> this.parseCard(respDTO));
        return respDTO;
    }

    private void parseCard(EbayListingSearchRespDTO respDTO) {
        for (EbayListingItemDTO itemSummary : respDTO.getItemSummaries()) {
            cardParseHelper.processItem(
                    itemSummary,
                    EbayListingItemDTO::getTitle,
                    EbayListingItemDTO::getImageUrl,
                    "ebay_listing",
                    (item, cardBase) -> {
                        StarcardAgentCardPriceListingDO priceListingDO = new StarcardAgentCardPriceListingDO()
                                .setCardBaseId(cardBase.getId())
                                .setSource("ebay_listing")
                                .setSourceType(AgentCardSourceTypeEnum.API.getCode())
                                .setListingType(StrUtil.join(StrUtil.COMMA, item.getBuyingOptions()))
                                .setPriceOriginal(StrUtil.isNotBlank(item.getPrice()) ? new BigDecimal(item.getPrice()) : null)
                                .setCurrencyOriginal(item.getCurrency())
                                .setListingUrl(item.getItemWebUrl())
                                .setSellerId(item.getSellerUsername())
                                .setBidCount(item.getBidCount())
                                .setCurrentBid(StrUtil.isNotBlank(item.getBidPrice()) ? new BigDecimal(item.getBidPrice()) : null);
                        starcardAgentCardPriceListingService.insert(priceListingDO);
                    }
            );
        }
    }
}
