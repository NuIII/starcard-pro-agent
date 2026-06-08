package com.starcard.module.agent.service.agentdatagoldin;

import com.starcard.module.agent.controller.app.agentsearch.vo.AppStarcardAgentDataGoldinPageReqVO;
import com.starcard.module.agent.controller.app.agentsearch.vo.AppStarcardAgentDataGoldinRespVO;
import com.starcard.module.agent.dal.dataobject.agentdatagoldin.StarcardAgentDataGoldinDO;
import com.starcard.framework.common.pojo.PageResult;

/**
 * agent所需数据（Goldin） Service 接口
 *
 * @author QiCheng.Wang
 */
public interface StarcardAgentDataGoldinService {

    /**
     * 获得agent所需数据（Goldin）
     *
     * @param id 编号
     * @return agent所需数据（Goldin）
     */
    StarcardAgentDataGoldinDO getStarcardAgentDataGoldin(Long id);

    /**
     * 获得agent所需数据（Goldin）分页
     *
     * @param pageReqVO 分页查询
     * @return agent所需数据（Goldin）分页
     */
    PageResult<StarcardAgentDataGoldinDO> getStarcardAgentDataGoldinPage(AppStarcardAgentDataGoldinPageReqVO pageReqVO);

    /**
     * 获得agent所需数据（Goldin）分页（含totalPrice计算）
     *
     * @param pageReqVO 分页查询
     * @return agent所需数据（Goldin）分页 VO
     */
    PageResult<AppStarcardAgentDataGoldinRespVO> getStarcardAgentDataGoldinPageVO(AppStarcardAgentDataGoldinPageReqVO pageReqVO);

    /**
     * 从 Goldin API 分页同步数据到本地数据库
     *
     * @return 同步结果摘要
     */
    String syncDataFromGoldin();

    /**
     * 重新处理所有 Goldin 数据（从 DB 流式查询，解析后入卡牌库）
     */
    void reprocessGoldinData();

}