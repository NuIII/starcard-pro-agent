package com.starcard.module.infra.dal.mysql.ocr;

import com.starcard.framework.common.pojo.PageResult;
import com.starcard.framework.mybatis.core.mapper.BaseMapperX;
import com.starcard.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.starcard.module.infra.controller.admin.ocr.vo.OcrConfigPageReqVO;
import com.starcard.module.infra.dal.dataobject.ocr.OcrConfigDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface OcrConfigMapper extends BaseMapperX<OcrConfigDO> {

    default PageResult<OcrConfigDO> selectPage(OcrConfigPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<OcrConfigDO>()
                .likeIfPresent(OcrConfigDO::getName, reqVO.getName())
                .eqIfPresent(OcrConfigDO::getPlatform, reqVO.getPlatform())
                .betweenIfPresent(OcrConfigDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(OcrConfigDO::getId));
    }

    default OcrConfigDO selectByMaster() {
        return selectOne(OcrConfigDO::getMaster, true);
    }

}
