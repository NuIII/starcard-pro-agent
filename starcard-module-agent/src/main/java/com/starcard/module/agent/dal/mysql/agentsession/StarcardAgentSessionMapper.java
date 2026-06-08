package com.starcard.module.agent.dal.mysql.agentsession;

import java.util.*;

import cn.hutool.core.collection.CollUtil;
import com.starcard.framework.common.pojo.PageResult;
import com.starcard.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.starcard.framework.mybatis.core.mapper.BaseMapperX;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.starcard.module.agent.dal.dataobject.agentsession.StarcardAgentSessionDO;
import org.apache.ibatis.annotations.Mapper;
import com.starcard.module.agent.controller.admin.agentsession.vo.*;

/**
 * 会话记录 Mapper
 *
 * @author QiCheng.Wang
 */
@Mapper
public interface StarcardAgentSessionMapper extends BaseMapperX<StarcardAgentSessionDO> {

    default PageResult<StarcardAgentSessionDO> selectPage(StarcardAgentSessionPageReqVO reqVO) {
        LambdaQueryWrapperX<StarcardAgentSessionDO> wrapper = new LambdaQueryWrapperX<StarcardAgentSessionDO>()
                .eqIfPresent(StarcardAgentSessionDO::getUserId, reqVO.getUserId())
                .likeIfPresent(StarcardAgentSessionDO::getUserNickname, reqVO.getUserNickname())
                .betweenIfPresent(StarcardAgentSessionDO::getCreateTime, reqVO.getCreateTime());

        if (CollUtil.isNotEmpty(reqVO.getSceneTypeList())) {
            List<String> sceneTypeList = reqVO.getSceneTypeList();
            wrapper.and(w -> {
                for (int i = 0; i < sceneTypeList.size(); i++) {
                    String sceneType = sceneTypeList.get(i);
                    if (i == 0) {
                        w.apply("FIND_IN_SET({0}, scene_type) > 0", sceneType);
                    } else {
                        w.or().apply("FIND_IN_SET({0}, scene_type) > 0", sceneType);
                    }
                }
            });
        }

        return selectPage(reqVO, wrapper.orderByDesc(StarcardAgentSessionDO::getId));
    }


    default StarcardAgentSessionDO selectBySessionIdAndUserId(String sessionId, Long userId) {
        return selectOne(StarcardAgentSessionDO::getSessionId, sessionId,
                StarcardAgentSessionDO::getUserId, userId);
    }

    default List<StarcardAgentSessionDO> selectListBySessionId(String sessionId) {
        return selectList(StarcardAgentSessionDO::getSessionId, sessionId);
    }

    default int updateMessageCountBySessionIdAndUserId(String sessionId, Long userId) {
        return update(null, new UpdateWrapper<StarcardAgentSessionDO>()
                .eq("session_id", sessionId)
                .eq("user_id", userId)
                .setSql("message_count = message_count + 1"));
    }

}