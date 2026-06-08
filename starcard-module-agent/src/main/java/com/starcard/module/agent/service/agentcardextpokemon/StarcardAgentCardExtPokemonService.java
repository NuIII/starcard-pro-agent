package com.starcard.module.agent.service.agentcardextpokemon;

import java.util.*;
import jakarta.validation.*;
import com.starcard.module.agent.controller.admin.agentcardextpokemon.vo.*;
import com.starcard.module.agent.dal.dataobject.agentcardextpokemon.StarcardAgentCardExtPokemonDO;
import com.starcard.framework.common.pojo.PageResult;
import com.starcard.framework.common.pojo.PageParam;

/**
 * 卡牌宝可梦扩展 Service 接口
 *
 * @author QiCheng.Wang
 */
public interface StarcardAgentCardExtPokemonService {

    /**
     * 创建卡牌宝可梦扩展
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createStarcardAgentCardExtPokemon(@Valid StarcardAgentCardExtPokemonSaveReqVO createReqVO);

    /**
     * 更新卡牌宝可梦扩展
     *
     * @param updateReqVO 更新信息
     */
    void updateStarcardAgentCardExtPokemon(@Valid StarcardAgentCardExtPokemonSaveReqVO updateReqVO);

    /**
     * 删除卡牌宝可梦扩展
     *
     * @param id 编号
     */
    void deleteStarcardAgentCardExtPokemon(Long id);

    /**
    * 批量删除卡牌宝可梦扩展
    *
    * @param ids 编号
    */
    void deleteStarcardAgentCardExtPokemonListByIds(List<Long> ids);

    /**
     * 获得卡牌宝可梦扩展
     *
     * @param id 编号
     * @return 卡牌宝可梦扩展
     */
    StarcardAgentCardExtPokemonDO getStarcardAgentCardExtPokemon(Long id);

    /**
     * 获得卡牌宝可梦扩展分页
     *
     * @param pageReqVO 分页查询
     * @return 卡牌宝可梦扩展分页
     */
    PageResult<StarcardAgentCardExtPokemonDO> getStarcardAgentCardExtPokemonPage(StarcardAgentCardExtPokemonPageReqVO pageReqVO);

    Long insertOrUpdate(StarcardAgentCardExtPokemonDO starcardAgentCardExtPokemonDO);
}