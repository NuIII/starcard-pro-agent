package com.starcard.module.agent.dal.mysql.agentconfigpsa;

import com.starcard.framework.mybatis.core.mapper.BaseMapperX;
import com.starcard.module.agent.dal.dataobject.agentconfigpsa.StarcardAgentPsaConfigDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * PSA 配置 Mapper
 *
 * @author 星卡
 */
@Mapper
public interface StarcardAgentPsaConfigMapper extends BaseMapperX<StarcardAgentPsaConfigDO> {

    default StarcardAgentPsaConfigDO selectByMaster() {
        return selectOne(StarcardAgentPsaConfigDO::getMaster, true);
    }

}
