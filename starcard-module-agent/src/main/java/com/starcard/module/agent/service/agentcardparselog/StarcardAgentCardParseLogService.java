package com.starcard.module.agent.service.agentcardparselog;

import java.util.*;
import jakarta.validation.*;
import com.starcard.module.agent.controller.admin.agentcardparselog.vo.*;
import com.starcard.module.agent.dal.dataobject.agentcardparselog.StarcardAgentCardParseLogDO;
import com.starcard.framework.common.pojo.PageResult;
import com.starcard.framework.common.pojo.PageParam;

/**
 * 卡牌解析日志 Service 接口
 *
 * @author QiCheng.Wang
 */
public interface StarcardAgentCardParseLogService {

    /**
     * 更新卡牌解析日志
     *
     * @param updateReqVO 更新信息
     */
    void updateStarcardAgentCardParseLog(@Valid StarcardAgentCardParseLogSaveReqVO updateReqVO);

    /**
     * 删除卡牌解析日志
     *
     * @param id 编号
     */
    void deleteStarcardAgentCardParseLog(Long id);

    /**
    * 批量删除卡牌解析日志
    *
    * @param ids 编号
    */
    void deleteStarcardAgentCardParseLogListByIds(List<Long> ids);

    /**
     * 获得卡牌解析日志
     *
     * @param id 编号
     * @return 卡牌解析日志
     */
    StarcardAgentCardParseLogDO getStarcardAgentCardParseLog(Long id);

    /**
     * 获得卡牌解析日志分页
     *
     * @param pageReqVO 分页查询
     * @return 卡牌解析日志分页
     */
    PageResult<StarcardAgentCardParseLogDO> getStarcardAgentCardParseLogPage(StarcardAgentCardParseLogPageReqVO pageReqVO);

    /**
     * 插入解析日志（内部调用，不经过 VO 转换）
     *
     * @param logDO 日志 DO
     */
    void insert(StarcardAgentCardParseLogDO logDO);

    /**
     * 插入解析日志，title 已存在时忽略（基于唯一索引）
     *
     * @param logDO 日志 DO
     */
    void insertIgnore(StarcardAgentCardParseLogDO logDO);

}