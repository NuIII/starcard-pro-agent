package com.starcard.module.agent.service.agentcardpricesold;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import com.starcard.module.agent.controller.admin.agentcardpricesold.vo.*;
import com.starcard.module.agent.dal.dataobject.agentcardpricesold.StarcardAgentCardPriceSoldDO;
import com.starcard.framework.common.pojo.PageResult;
import com.starcard.framework.common.pojo.PageParam;
import com.starcard.framework.common.util.object.BeanUtils;

import com.starcard.module.agent.dal.mysql.agentcardpricesold.StarcardAgentCardPriceSoldMapper;

import static com.starcard.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.starcard.framework.common.util.collection.CollectionUtils.convertList;
import static com.starcard.framework.common.util.collection.CollectionUtils.diffList;
import static com.starcard.module.agent.enums.ErrorCodeConstants.*;

/**
 * 卡牌已售价格 Service 实现类
 *
 * @author QiCheng.Wang
 */
@Service
@Validated
public class StarcardAgentCardPriceSoldServiceImpl implements StarcardAgentCardPriceSoldService {

    @Resource
    private StarcardAgentCardPriceSoldMapper starcardAgentCardPriceSoldMapper;


    private void validateStarcardAgentCardPriceSoldExists(Long id) {
        if (starcardAgentCardPriceSoldMapper.selectById(id) == null) {
            throw exception(STARCARD_AGENT_CARD_PRICE_SOLD_NOT_EXISTS);
        }
    }

    @Override
    public StarcardAgentCardPriceSoldDO getStarcardAgentCardPriceSold(Long id) {
        return starcardAgentCardPriceSoldMapper.selectById(id);
    }

    @Override
    public PageResult<StarcardAgentCardPriceSoldDO> getStarcardAgentCardPriceSoldPage(StarcardAgentCardPriceSoldPageReqVO pageReqVO) {
        return starcardAgentCardPriceSoldMapper.selectPage(pageReqVO);
    }

}