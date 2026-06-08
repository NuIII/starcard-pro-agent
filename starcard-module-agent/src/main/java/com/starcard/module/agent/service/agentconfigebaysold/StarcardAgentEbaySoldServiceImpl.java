package com.starcard.module.agent.service.agentconfigebaysold;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.starcard.module.agent.dal.dataobject.agentcardpricesold.StarcardAgentCardPriceSoldDO;
import com.starcard.module.agent.dal.mysql.agentcardpricesold.StarcardAgentCardPriceSoldMapper;
import com.starcard.module.agent.enums.AgentCardSourceTypeEnum;
import com.starcard.module.agent.framework.ebaysold.core.client.EbaySoldClient;
import com.starcard.module.agent.framework.ebaysold.core.dto.EbaySoldItemDTO;
import com.starcard.module.agent.framework.ebaysold.core.dto.EbaySoldSearchRespDTO;
import com.starcard.module.agent.service.agentcardparse.AgentCardParseHelper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * eBay Sold 配置 Service 实现类
 *
 * @author 星卡
 */
@Service
@Validated
@Slf4j
public class StarcardAgentEbaySoldServiceImpl implements StarcardAgentEbaySoldService {

    @Resource
    private StarcardAgentEbaySoldConfigService ebaySoldConfigService;
    @Resource
    private AgentCardParseHelper cardParseHelper;
    @Resource
    private StarcardAgentCardPriceSoldMapper starcardAgentCardPriceSoldMapper;
    @Resource(name = "asyncExecutor")
    private ThreadPoolTaskExecutor asyncExecutor;


    @Override
    public EbaySoldSearchRespDTO search(Long id, String keyword) {
        EbaySoldClient ebaySoldClient = ebaySoldConfigService.getMasterEbaySoldClient();
        if (id != null) {
            ebaySoldClient = ebaySoldConfigService.getEbaySoldClient(id);
        }
        EbaySoldSearchRespDTO respDTO = ebaySoldClient.search(keyword);
        asyncExecutor.execute(() -> this.parseCard(respDTO));
        return respDTO;
    }

    private void parseCard(EbaySoldSearchRespDTO respDTO) {
        for (EbaySoldItemDTO itemSummary : respDTO.getItems()) {
            cardParseHelper.processItem(
                    itemSummary,
                    EbaySoldItemDTO::getTitle,
                    EbaySoldItemDTO::getUrl,
                    "ebay_sold",
                    (item, cardBase) -> {
                        StarcardAgentCardPriceSoldDO priceSoldDO = new StarcardAgentCardPriceSoldDO()
                                .setCardBaseId(cardBase.getId())
                                .setSource("ebay_sold")
                                .setSourceType(AgentCardSourceTypeEnum.API.getCode())
                                .setSoldPrice(StrUtil.isNotBlank(item.getSoldPrice()) ? new BigDecimal(item.getSoldPrice()) : null)
                                .setShippingFee(StrUtil.isNotBlank(item.getShippingPrice()) ? new BigDecimal(item.getShippingPrice()) : null)
                                .setCurrencyOriginal(item.getSoldCurrency())
                                .setSoldDate(parseSoldDate(item.getEndedAt()))
                                .setGrade(cardBase.getGrade())
                                .setGrader(cardBase.getGrader());
                        starcardAgentCardPriceSoldMapper.insert(priceSoldDO);
                    }
            );
        }
    }

    /**
     * 解析成交日期（支持 ISO 8601 带时区格式，如 2026-05-14T00:00:00.000Z）
     */
    private LocalDateTime parseSoldDate(String endedAt) {
        if (StrUtil.isBlank(endedAt)) {
            return null;
        }
        try {
            return DateUtil.toLocalDateTime(DateUtil.parse(endedAt));
        } catch (Exception e) {
            log.warn("[parseSoldDate] 日期解析失败: {}", endedAt);
            return null;
        }
    }

}
