package com.starcard.module.agent.controller.admin.agentsession.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.starcard.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.starcard.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 会话记录分页 Request VO")
@Data
public class StarcardAgentSessionPageReqVO extends PageParam {



    @Schema(description = "用户Id", example = "11")
    private Long userId;

    @Schema(description = "用户昵称", example = "赵六")
    private String userNickname;

    @Schema(description = "场景类型", example = "1,2")
    private List<String> sceneTypeList;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}