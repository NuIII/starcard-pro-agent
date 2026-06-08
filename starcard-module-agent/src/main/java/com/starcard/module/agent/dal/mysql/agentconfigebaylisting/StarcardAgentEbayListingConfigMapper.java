package com.starcard.module.agent.dal.mysql.agentconfigebaylisting;

import com.starcard.framework.mybatis.core.mapper.BaseMapperX;
import com.starcard.module.agent.dal.dataobject.agentconfigebaylisting.StarcardAgentEbayListingConfigDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * eBay Listing 配置 Mapper
 *
 * @author 星卡
 */
@Mapper
public interface StarcardAgentEbayListingConfigMapper extends BaseMapperX<StarcardAgentEbayListingConfigDO> {

    default StarcardAgentEbayListingConfigDO selectByMaster() {
        return selectOne(StarcardAgentEbayListingConfigDO::getMaster, true);
    }

}
