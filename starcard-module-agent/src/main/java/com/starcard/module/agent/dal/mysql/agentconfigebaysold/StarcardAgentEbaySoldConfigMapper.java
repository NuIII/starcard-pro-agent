package com.starcard.module.agent.dal.mysql.agentconfigebaysold;

import com.starcard.framework.mybatis.core.mapper.BaseMapperX;
import com.starcard.module.agent.dal.dataobject.agentconfigebaysold.StarcardAgentEbaySoldConfigDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * eBay Sold 配置 Mapper
 *
 * @author 星卡
 */
@Mapper
public interface StarcardAgentEbaySoldConfigMapper extends BaseMapperX<StarcardAgentEbaySoldConfigDO> {

    default StarcardAgentEbaySoldConfigDO selectByMaster() {
        return selectOne(StarcardAgentEbaySoldConfigDO::getMaster, true);
    }

}
