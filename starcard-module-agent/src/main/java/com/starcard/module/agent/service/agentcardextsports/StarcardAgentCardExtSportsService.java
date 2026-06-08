package com.starcard.module.agent.service.agentcardextsports;

import java.util.*;
import jakarta.validation.*;
import com.starcard.module.agent.controller.admin.agentcardextsports.vo.*;
import com.starcard.module.agent.dal.dataobject.agentcardextsports.StarcardAgentCardExtSportsDO;
import com.starcard.framework.common.pojo.PageResult;
import com.starcard.framework.common.pojo.PageParam;

/**
 * 卡牌球星卡扩展 Service 接口
 *
 * @author QiCheng.Wang
 */
public interface StarcardAgentCardExtSportsService {

    /**
     * 创建卡牌球星卡扩展
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createStarcardAgentCardExtSports(@Valid StarcardAgentCardExtSportsSaveReqVO createReqVO);

    /**
     * 更新卡牌球星卡扩展
     *
     * @param updateReqVO 更新信息
     */
    void updateStarcardAgentCardExtSports(@Valid StarcardAgentCardExtSportsSaveReqVO updateReqVO);

    /**
     * 删除卡牌球星卡扩展
     *
     * @param id 编号
     */
    void deleteStarcardAgentCardExtSports(Long id);

    /**
    * 批量删除卡牌球星卡扩展
    *
    * @param ids 编号
    */
    void deleteStarcardAgentCardExtSportsListByIds(List<Long> ids);

    /**
     * 获得卡牌球星卡扩展
     *
     * @param id 编号
     * @return 卡牌球星卡扩展
     */
    StarcardAgentCardExtSportsDO getStarcardAgentCardExtSports(Long id);

    /**
     * 获得卡牌球星卡扩展分页
     *
     * @param pageReqVO 分页查询
     * @return 卡牌球星卡扩展分页
     */
    PageResult<StarcardAgentCardExtSportsDO> getStarcardAgentCardExtSportsPage(StarcardAgentCardExtSportsPageReqVO pageReqVO);

    Long insertOrUpdate(StarcardAgentCardExtSportsDO starcardAgentCardExtSports);

}