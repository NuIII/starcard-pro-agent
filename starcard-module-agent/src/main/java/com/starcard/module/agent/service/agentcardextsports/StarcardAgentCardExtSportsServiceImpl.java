package com.starcard.module.agent.service.agentcardextsports;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import com.starcard.module.agent.controller.admin.agentcardextsports.vo.*;
import com.starcard.module.agent.dal.dataobject.agentcardextsports.StarcardAgentCardExtSportsDO;
import com.starcard.framework.common.pojo.PageResult;
import com.starcard.framework.common.pojo.PageParam;
import com.starcard.framework.common.util.object.BeanUtils;

import com.starcard.module.agent.dal.mysql.agentcardextsports.StarcardAgentCardExtSportsMapper;

import static com.starcard.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.starcard.framework.common.util.collection.CollectionUtils.convertList;
import static com.starcard.framework.common.util.collection.CollectionUtils.diffList;
import static com.starcard.module.agent.enums.ErrorCodeConstants.*;

/**
 * 卡牌球星卡扩展 Service 实现类
 *
 * @author QiCheng.Wang
 */
@Service
@Validated
public class StarcardAgentCardExtSportsServiceImpl implements StarcardAgentCardExtSportsService {

    @Resource
    private StarcardAgentCardExtSportsMapper starcardAgentCardExtSportsMapper;

    @Override
    public Long createStarcardAgentCardExtSports(StarcardAgentCardExtSportsSaveReqVO createReqVO) {
        // 插入
        StarcardAgentCardExtSportsDO starcardAgentCardExtSports = BeanUtils.toBean(createReqVO, StarcardAgentCardExtSportsDO.class);
        starcardAgentCardExtSportsMapper.insert(starcardAgentCardExtSports);

        // 返回
        return starcardAgentCardExtSports.getId();
    }

    @Override
    public void updateStarcardAgentCardExtSports(StarcardAgentCardExtSportsSaveReqVO updateReqVO) {
        // 校验存在
        validateStarcardAgentCardExtSportsExists(updateReqVO.getId());
        // 更新
        StarcardAgentCardExtSportsDO updateObj = BeanUtils.toBean(updateReqVO, StarcardAgentCardExtSportsDO.class);
        starcardAgentCardExtSportsMapper.updateById(updateObj);
    }

    @Override
    public void deleteStarcardAgentCardExtSports(Long id) {
        // 校验存在
        validateStarcardAgentCardExtSportsExists(id);
        // 删除
        starcardAgentCardExtSportsMapper.deleteById(id);
    }

    @Override
        public void deleteStarcardAgentCardExtSportsListByIds(List<Long> ids) {
        // 删除
        starcardAgentCardExtSportsMapper.deleteByIds(ids);
        }


    private void validateStarcardAgentCardExtSportsExists(Long id) {
        if (starcardAgentCardExtSportsMapper.selectById(id) == null) {
            throw exception(STARCARD_AGENT_CARD_EXT_SPORTS_NOT_EXISTS);
        }
    }

    @Override
    public StarcardAgentCardExtSportsDO getStarcardAgentCardExtSports(Long id) {
        return starcardAgentCardExtSportsMapper.selectById(id);
    }

    @Override
    public PageResult<StarcardAgentCardExtSportsDO> getStarcardAgentCardExtSportsPage(StarcardAgentCardExtSportsPageReqVO pageReqVO) {
        return starcardAgentCardExtSportsMapper.selectPage(pageReqVO);
    }

    @Override
    public Long insertOrUpdate(StarcardAgentCardExtSportsDO starcardAgentCardExtSports) {
        // 插入
        starcardAgentCardExtSportsMapper.insertOrUpdate(starcardAgentCardExtSports);
        // 返回
        return starcardAgentCardExtSports.getId();
    }


}