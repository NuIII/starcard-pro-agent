package com.starcard.module.agent.service.agentcardpricesold;

import java.util.*;
import jakarta.validation.*;
import com.starcard.module.agent.controller.admin.agentcardpricesold.vo.*;
import com.starcard.module.agent.dal.dataobject.agentcardpricesold.StarcardAgentCardPriceSoldDO;
import com.starcard.framework.common.pojo.PageResult;
import com.starcard.framework.common.pojo.PageParam;

/**
 * 卡牌已售价格 Service 接口
 *
 * @author QiCheng.Wang
 */
public interface StarcardAgentCardPriceSoldService {

    /**
     * 获得卡牌已售价格
     *
     * @param id 编号
     * @return 卡牌已售价格
     */
    StarcardAgentCardPriceSoldDO getStarcardAgentCardPriceSold(Long id);

    /**
     * 获得卡牌已售价格分页
     *
     * @param pageReqVO 分页查询
     * @return 卡牌已售价格分页
     */
    PageResult<StarcardAgentCardPriceSoldDO> getStarcardAgentCardPriceSoldPage(StarcardAgentCardPriceSoldPageReqVO pageReqVO);

}