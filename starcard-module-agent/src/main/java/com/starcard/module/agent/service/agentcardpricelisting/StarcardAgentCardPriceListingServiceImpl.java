package com.starcard.module.agent.service.agentcardpricelisting;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.starcard.module.agent.enums.AgentCardListingTypeEnum;
import com.starcard.module.agent.enums.AgentCardSourceTypeEnum;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.*;
import com.starcard.module.agent.controller.admin.agentcardpricelisting.vo.*;
import com.starcard.module.agent.dal.dataobject.agentcardpricelisting.StarcardAgentCardPriceListingDO;
import com.starcard.framework.common.pojo.PageResult;
import com.starcard.framework.common.pojo.PageParam;
import com.starcard.framework.common.util.object.BeanUtils;

import com.starcard.module.agent.dal.mysql.agentcardpricelisting.StarcardAgentCardPriceListingMapper;

import static com.starcard.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.starcard.framework.common.util.collection.CollectionUtils.convertList;
import static com.starcard.framework.common.util.collection.CollectionUtils.diffList;
import static com.starcard.module.agent.enums.ErrorCodeConstants.*;

/**
 * 卡牌在售价格 Service 实现类
 *
 * @author QiCheng.Wang
 */
@Service
@Validated
public class StarcardAgentCardPriceListingServiceImpl implements StarcardAgentCardPriceListingService {

    @Resource
    private StarcardAgentCardPriceListingMapper starcardAgentCardPriceListingMapper;


    private void validateStarcardAgentCardPriceListingExists(Long id) {
        if (starcardAgentCardPriceListingMapper.selectById(id) == null) {
            throw exception(STARCARD_AGENT_CARD_PRICE_LISTING_NOT_EXISTS);
        }
    }

    @Override
    public StarcardAgentCardPriceListingDO getStarcardAgentCardPriceListing(Long id) {
        return starcardAgentCardPriceListingMapper.selectById(id);
    }

    @Override
    public PageResult<StarcardAgentCardPriceListingRespVO> getStarcardAgentCardPriceListingPage(StarcardAgentCardPriceListingPageReqVO pageReqVO) {
        PageResult<StarcardAgentCardPriceListingDO> pageResult = starcardAgentCardPriceListingMapper.selectPage(pageReqVO);
        PageResult<StarcardAgentCardPriceListingRespVO> result = BeanUtils.toBean(pageResult, StarcardAgentCardPriceListingRespVO.class);
        if (CollUtil.isEmpty(result.getList())) {
            return result;
        }
        for (StarcardAgentCardPriceListingRespVO respVO : result.getList()) {
            respVO.setPrice(getPrice(BeanUtils.toBean(respVO, StarcardAgentCardPriceListingDO.class)));
            List<String> listingTypeList = StrUtil.split(respVO.getListingType(), StrUtil.COMMA);
            //转换成中文
            respVO.setListingTypeList(convertList(listingTypeList, AgentCardListingTypeEnum::getShowName));
            respVO.setSourceTypeName(AgentCardSourceTypeEnum.getNameByCode(respVO.getSourceType()));
        }
        return result;
    }

    @Override
    public BigDecimal getPrice(StarcardAgentCardPriceListingDO price) {
        if (price == null) {
            return null;
        }
        String listingType = price.getListingType();
        if (StrUtil.isBlank(listingType)) {
            return price.getPriceOriginal();
        }
        // 遍历逗号分隔的 listingType，优先判断是否为一口价(2)或可议价(3)
        for (String type : StrUtil.split(listingType, StrUtil.COMMA)) {
            type = type.trim();
            if (StrUtil.equalsIgnoreCase(type, AgentCardListingTypeEnum.FIXED_PRICE.getName()) || StrUtil.equalsIgnoreCase(type, AgentCardListingTypeEnum.BEST_OFFER.getName())) {
                return price.getPriceOriginal();
            }
        }
        // 拍卖(1)，取 currentBid，没有出价则退到 priceOriginal
        return price.getCurrentBid() != null ? price.getCurrentBid() : price.getPriceOriginal();
    }

    /**
     * 创建卡牌在售价格
     *
     * @return 编号
     */
    @Override
    public void insert(StarcardAgentCardPriceListingDO starcardAgentCardPriceListingDO) {
        starcardAgentCardPriceListingMapper.insert(starcardAgentCardPriceListingDO);
    }

    @Override
    public List<StarcardAgentCardPriceListingDO> listByCardBaseIds(Collection<Long> cardBaseIds) {
        return starcardAgentCardPriceListingMapper.selectList(
                StarcardAgentCardPriceListingDO::getCardBaseId, cardBaseIds);
    }

}