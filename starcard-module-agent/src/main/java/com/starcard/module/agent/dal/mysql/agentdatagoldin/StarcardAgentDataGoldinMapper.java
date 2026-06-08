package com.starcard.module.agent.dal.mysql.agentdatagoldin;

import com.starcard.framework.common.pojo.PageResult;
import com.starcard.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.starcard.framework.mybatis.core.mapper.BaseMapperX;
import com.starcard.module.agent.controller.app.agentsearch.vo.AppStarcardAgentDataGoldinPageReqVO;
import com.starcard.module.agent.dal.dataobject.agentdatagoldin.StarcardAgentDataGoldinDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.mapping.ResultSetType;
import org.apache.ibatis.session.ResultHandler;

/**
 * agent所需数据（Goldin） Mapper
 *
 * @author QiCheng.Wang
 */
@Mapper
public interface StarcardAgentDataGoldinMapper extends BaseMapperX<StarcardAgentDataGoldinDO> {

    default PageResult<StarcardAgentDataGoldinDO> selectPage(AppStarcardAgentDataGoldinPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<StarcardAgentDataGoldinDO>()
                .likeIfPresent(StarcardAgentDataGoldinDO::getTitle, reqVO.getKeyword())
                .orderByDesc(StarcardAgentDataGoldinDO::getId));
    }

    @Options(fetchSize = Integer.MIN_VALUE, resultSetType = ResultSetType.FORWARD_ONLY)
    void scanAllWithTitle(ResultHandler<StarcardAgentDataGoldinDO> handler);

}