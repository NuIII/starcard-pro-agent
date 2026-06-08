package com.starcard.module.agent.service.agentcardextpokemon;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import com.starcard.module.agent.controller.admin.agentcardextpokemon.vo.*;
import com.starcard.module.agent.dal.dataobject.agentcardextpokemon.StarcardAgentCardExtPokemonDO;
import com.starcard.framework.common.pojo.PageResult;
import com.starcard.framework.common.pojo.PageParam;
import com.starcard.framework.common.util.object.BeanUtils;

import com.starcard.module.agent.dal.mysql.agentcardextpokemon.StarcardAgentCardExtPokemonMapper;

import static com.starcard.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.starcard.framework.common.util.collection.CollectionUtils.convertList;
import static com.starcard.framework.common.util.collection.CollectionUtils.diffList;
import static com.starcard.module.agent.enums.ErrorCodeConstants.*;

/**
 * 卡牌宝可梦扩展 Service 实现类
 *
 * @author QiCheng.Wang
 */
@Service
@Validated
public class StarcardAgentCardExtPokemonServiceImpl implements StarcardAgentCardExtPokemonService {

    @Resource
    private StarcardAgentCardExtPokemonMapper starcardAgentCardExtPokemonMapper;

    @Override
    public Long createStarcardAgentCardExtPokemon(StarcardAgentCardExtPokemonSaveReqVO createReqVO) {
        // 插入
        StarcardAgentCardExtPokemonDO starcardAgentCardExtPokemon = BeanUtils.toBean(createReqVO, StarcardAgentCardExtPokemonDO.class);
        starcardAgentCardExtPokemonMapper.insert(starcardAgentCardExtPokemon);

        // 返回
        return starcardAgentCardExtPokemon.getId();
    }

    @Override
    public void updateStarcardAgentCardExtPokemon(StarcardAgentCardExtPokemonSaveReqVO updateReqVO) {
        // 校验存在
        validateStarcardAgentCardExtPokemonExists(updateReqVO.getId());
        // 更新
        StarcardAgentCardExtPokemonDO updateObj = BeanUtils.toBean(updateReqVO, StarcardAgentCardExtPokemonDO.class);
        starcardAgentCardExtPokemonMapper.updateById(updateObj);
    }

    @Override
    public void deleteStarcardAgentCardExtPokemon(Long id) {
        // 校验存在
        validateStarcardAgentCardExtPokemonExists(id);
        // 删除
        starcardAgentCardExtPokemonMapper.deleteById(id);
    }

    @Override
        public void deleteStarcardAgentCardExtPokemonListByIds(List<Long> ids) {
        // 删除
        starcardAgentCardExtPokemonMapper.deleteByIds(ids);
        }


    private void validateStarcardAgentCardExtPokemonExists(Long id) {
        if (starcardAgentCardExtPokemonMapper.selectById(id) == null) {
            throw exception(STARCARD_AGENT_CARD_EXT_POKEMON_NOT_EXISTS);
        }
    }

    @Override
    public StarcardAgentCardExtPokemonDO getStarcardAgentCardExtPokemon(Long id) {
        return starcardAgentCardExtPokemonMapper.selectById(id);
    }

    @Override
    public PageResult<StarcardAgentCardExtPokemonDO> getStarcardAgentCardExtPokemonPage(StarcardAgentCardExtPokemonPageReqVO pageReqVO) {
        return starcardAgentCardExtPokemonMapper.selectPage(pageReqVO);
    }

    @Override
    public Long insertOrUpdate(StarcardAgentCardExtPokemonDO starcardAgentCardExtPokemonDO) {
        // 插入
        starcardAgentCardExtPokemonMapper.insertOrUpdate(starcardAgentCardExtPokemonDO);
        // 返回
        return starcardAgentCardExtPokemonDO.getId();
    }

}