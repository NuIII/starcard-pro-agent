package com.starcard.module.agent.service.agentcardbase;

import cn.hutool.core.collection.CollUtil;
import com.starcard.framework.common.pojo.PageResult;
import com.starcard.framework.common.util.object.BeanUtils;
import com.starcard.module.agent.controller.admin.agentcardbase.vo.StarcardAgentCardBasePageReqVO;
import com.starcard.module.agent.controller.admin.agentcardbase.vo.StarcardAgentCardBaseRespVO;
import com.starcard.module.agent.dal.dataobject.agentcardbase.StarcardAgentCardBaseDO;
import com.starcard.module.agent.dal.dataobject.agentcardpricelisting.StarcardAgentCardPriceListingDO;
import com.starcard.module.agent.dal.mysql.agentcardbase.StarcardAgentCardBaseMapper;
import com.starcard.module.agent.enums.AgentCardBrandEnum;
import com.starcard.module.agent.enums.AgentCardCategoryEnum;
import com.starcard.module.agent.enums.AgentCardSourceTypeEnum;
import com.starcard.module.agent.service.agentcardpricelisting.StarcardAgentCardPriceListingService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static com.starcard.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.starcard.module.agent.enums.ErrorCodeConstants.STARCARD_AGENT_CARD_BASE_NOT_EXISTS;

/**
 * 卡牌基础主 Service 实现类
 *
 * @author QiCheng.Wang
 */
@Service
@Validated
public class StarcardAgentCardBaseServiceImpl implements StarcardAgentCardBaseService {

    @Resource
    private StarcardAgentCardBaseMapper starcardAgentCardBaseMapper;

    @Resource
    private StarcardAgentCardPriceListingService starcardAgentCardPriceListingService;


    private void validateStarcardAgentCardBaseExists(Long id) {
        if (starcardAgentCardBaseMapper.selectById(id) == null) {
            throw exception(STARCARD_AGENT_CARD_BASE_NOT_EXISTS);
        }
    }

    @Override
    public StarcardAgentCardBaseDO getStarcardAgentCardBase(Long id) {
        return starcardAgentCardBaseMapper.selectById(id);
    }

    @Override
    public PageResult<StarcardAgentCardBaseRespVO> getStarcardAgentCardBasePage(StarcardAgentCardBasePageReqVO pageReqVO) {
        PageResult<StarcardAgentCardBaseDO> starcardAgentCardBaseDOPageResult = starcardAgentCardBaseMapper.selectPage(pageReqVO);
        PageResult<StarcardAgentCardBaseRespVO> result = BeanUtils.toBean(starcardAgentCardBaseDOPageResult, StarcardAgentCardBaseRespVO.class);
        List<StarcardAgentCardBaseRespVO> list = result.getList();
        // 批量查询价格信息
        if (CollUtil.isEmpty(list)) {
            return result;
        }

        List<Long> cardBaseIds = list.stream().map(StarcardAgentCardBaseRespVO::getId).collect(Collectors.toList());
        List<StarcardAgentCardPriceListingDO> priceListings = starcardAgentCardPriceListingService.listByCardBaseIds(cardBaseIds);
        Map<Long, StarcardAgentCardPriceListingDO> priceMap = priceListings.stream()
                .collect(Collectors.toMap(
                        StarcardAgentCardPriceListingDO::getCardBaseId,
                        p -> p,
                        (v1, v2) -> v1.getId() > v2.getId() ? v1 : v2));
        for (StarcardAgentCardBaseRespVO vo : list) {
            vo.setBrandName(AgentCardBrandEnum.getFirstNameByCode(vo.getBrand()));
            vo.setCategoryName(AgentCardCategoryEnum.getShowNameByName(vo.getCategory()));

            StarcardAgentCardPriceListingDO priceListingDO = priceMap.get(vo.getId());
            if (priceListingDO != null) {
                BigDecimal price = starcardAgentCardPriceListingService.getPrice(priceListingDO);
                vo.setPrice(price);
                vo.setSourceName(priceListingDO.getSource());
                vo.setSourceTypeName(AgentCardSourceTypeEnum.getNameByCode(priceListingDO.getSourceType()));
                vo.setCurrency(priceListingDO.getCurrencyOriginal());
            }
        }
        return result;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public StarcardAgentCardBaseDO getOrCreateByUniqueKey(StarcardAgentCardBaseDO cardDO) {
        // 1. 根据 6 个唯一字段查询
        StarcardAgentCardBaseDO exist = starcardAgentCardBaseMapper.selectByUniqueKey(
                cardDO.getCategory(), cardDO.getBrand(), cardDO.getSeries(),
                cardDO.getSetName(), cardDO.getCardNumber(), cardDO.getParallelType());

        if (exist != null) {
            // 2. 存在则更新非唯一字段（评级信息、图片等）
            exist.setIsGraded(cardDO.getIsGraded());
            exist.setGrader(cardDO.getGrader());
            exist.setGrade(cardDO.getGrade());
            exist.setImageProductUrl(cardDO.getImageProductUrl());
            starcardAgentCardBaseMapper.updateById(exist);
            return exist;
        }

        // 3. 不存在则插入
        starcardAgentCardBaseMapper.insert(cardDO);
        return cardDO;
    }
}