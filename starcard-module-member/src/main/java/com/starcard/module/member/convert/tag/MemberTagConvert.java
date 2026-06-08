package com.starcard.module.member.convert.tag;

import com.starcard.framework.common.pojo.PageResult;
import com.starcard.module.member.controller.admin.tag.vo.MemberTagCreateReqVO;
import com.starcard.module.member.controller.admin.tag.vo.MemberTagRespVO;
import com.starcard.module.member.controller.admin.tag.vo.MemberTagUpdateReqVO;
import com.starcard.module.member.dal.dataobject.tag.MemberTagDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 会员标签 Convert
 *
 * @author 星卡
 */
@Mapper
public interface MemberTagConvert {

    MemberTagConvert INSTANCE = Mappers.getMapper(MemberTagConvert.class);

    MemberTagDO convert(MemberTagCreateReqVO bean);

    MemberTagDO convert(MemberTagUpdateReqVO bean);

    MemberTagRespVO convert(MemberTagDO bean);

    List<MemberTagRespVO> convertList(List<MemberTagDO> list);

    PageResult<MemberTagRespVO> convertPage(PageResult<MemberTagDO> page);

}
