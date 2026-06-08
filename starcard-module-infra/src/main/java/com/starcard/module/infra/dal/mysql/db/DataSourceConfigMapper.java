package com.starcard.module.infra.dal.mysql.db;

import com.starcard.framework.mybatis.core.mapper.BaseMapperX;
import com.starcard.module.infra.dal.dataobject.db.DataSourceConfigDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 数据源配置 Mapper
 *
 * @author 星卡
 */
@Mapper
public interface DataSourceConfigMapper extends BaseMapperX<DataSourceConfigDO> {
}
