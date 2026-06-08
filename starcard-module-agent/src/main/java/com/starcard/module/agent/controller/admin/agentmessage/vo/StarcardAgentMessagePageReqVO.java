package com.starcard.module.agent.controller.admin.agentmessage.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.starcard.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.starcard.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 会话消息分页 Request VO")
@Data
public class StarcardAgentMessagePageReqVO extends PageParam {

    private String sessionId;
    private Long userId;

}