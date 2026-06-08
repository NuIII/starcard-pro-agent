package com.starcard.module.agent.service.agentcardbase;

import com.starcard.framework.common.pojo.PageResult;
import com.starcard.module.agent.controller.admin.agentcardbase.vo.StarcardAgentCardBasePageReqVO;
import com.starcard.module.agent.controller.admin.agentcardbase.vo.StarcardAgentCardBaseRespVO;
import com.starcard.module.agent.dal.dataobject.agentcardbase.StarcardAgentCardBaseDO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 卡牌基础主 Service 接口
 *
 * @author QiCheng.Wang
 */
public interface StarcardAgentCardBaseService {

    /**
     * 获得卡牌基础主
     *
     * @param id 编号
     * @return 卡牌基础主
     */
    StarcardAgentCardBaseDO getStarcardAgentCardBase(Long id);

    /**
     * 获得卡牌基础主分页
     *
     * @param pageReqVO 分页查询
     * @return 卡牌基础主分页
     */
    PageResult<StarcardAgentCardBaseRespVO> getStarcardAgentCardBasePage(StarcardAgentCardBasePageReqVO pageReqVO);

    /**
     * 根据唯一键（category + brand + series + setName + cardNumber + parallelType）
     * 查询卡牌，存在则更新并返回，不存在则新增并返回
     *
     * @param cardDO 卡牌信息
     * @return 卡牌基础主
     */
    StarcardAgentCardBaseDO getOrCreateByUniqueKey(StarcardAgentCardBaseDO cardDO);

}