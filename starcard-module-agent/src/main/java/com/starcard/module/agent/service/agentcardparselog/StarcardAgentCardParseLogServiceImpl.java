package com.starcard.module.agent.service.agentcardparselog;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import com.starcard.module.agent.controller.admin.agentcardparselog.vo.*;
import com.starcard.module.agent.dal.dataobject.agentcardparselog.StarcardAgentCardParseLogDO;
import com.starcard.framework.common.pojo.PageResult;
import com.starcard.framework.common.pojo.PageParam;
import com.starcard.framework.common.util.object.BeanUtils;

import com.starcard.module.agent.dal.mysql.agentcardparselog.StarcardAgentCardParseLogMapper;

import static com.starcard.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.starcard.framework.common.util.collection.CollectionUtils.convertList;
import static com.starcard.framework.common.util.collection.CollectionUtils.diffList;
import static com.starcard.module.agent.enums.ErrorCodeConstants.*;

/**
 * 卡牌解析日志 Service 实现类
 *
 * @author QiCheng.Wang
 */
@Service
@Validated
public class StarcardAgentCardParseLogServiceImpl implements StarcardAgentCardParseLogService {

    @Resource
    private StarcardAgentCardParseLogMapper starcardAgentCardParseLogMapper;



    @Override
    public void updateStarcardAgentCardParseLog(StarcardAgentCardParseLogSaveReqVO updateReqVO) {
        // 校验存在
        validateStarcardAgentCardParseLogExists(updateReqVO.getId());
        // 更新
        StarcardAgentCardParseLogDO updateObj = BeanUtils.toBean(updateReqVO, StarcardAgentCardParseLogDO.class);
        starcardAgentCardParseLogMapper.updateById(updateObj);
    }

    @Override
    public void deleteStarcardAgentCardParseLog(Long id) {
        // 校验存在
        validateStarcardAgentCardParseLogExists(id);
        // 删除
        starcardAgentCardParseLogMapper.deleteById(id);
    }

    @Override
        public void deleteStarcardAgentCardParseLogListByIds(List<Long> ids) {
        // 删除
        starcardAgentCardParseLogMapper.deleteByIds(ids);
        }


    private void validateStarcardAgentCardParseLogExists(Long id) {
        if (starcardAgentCardParseLogMapper.selectById(id) == null) {
            throw exception(STARCARD_AGENT_CARD_PARSE_LOG_NOT_EXISTS);
        }
    }

    @Override
    public StarcardAgentCardParseLogDO getStarcardAgentCardParseLog(Long id) {
        return starcardAgentCardParseLogMapper.selectById(id);
    }

    @Override
    public PageResult<StarcardAgentCardParseLogDO> getStarcardAgentCardParseLogPage(StarcardAgentCardParseLogPageReqVO pageReqVO) {
        return starcardAgentCardParseLogMapper.selectPage(pageReqVO);
    }

    @Override
    public void insert(StarcardAgentCardParseLogDO logDO) {
        starcardAgentCardParseLogMapper.insert(logDO);
    }

    @Override
    public void insertIgnore(StarcardAgentCardParseLogDO logDO) {
        starcardAgentCardParseLogMapper.insertIgnore(logDO);
    }

}