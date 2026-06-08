package com.starcard.module.agent.controller.app.agentmessage.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 会话消息新增/修改 Request VO")
@Data
public class AppStarcardAgentMessageSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "3062")
    private Long id;

    private String userPhone;

    @Schema(description = "手机区号（如 86、1），为空默认 86", example = "86")
    private String areaCode;

    @Schema(description = "message_id", requiredMode = Schema.RequiredMode.REQUIRED, example = "615")
    @NotEmpty(message = "message_id不能为空")
    private String messageId;

    @Schema(description = "session_id", requiredMode = Schema.RequiredMode.REQUIRED, example = "3332")
    @NotEmpty(message = "session_id不能为空")
    private String sessionId;

    @Schema(description = "发送者角色（1-user；2-assistant）")
    private Integer role;

    @Schema(description = "用户id（role=1时有值）", example = "1550")
    private Long userId;

    @Schema(description = "场景类型（0-拒答；1-估价挂卖；2-找卡求购；3-最近成交价；4-PSA POP 查询；5-盲盒 Check List；6-组队平台；99-多场景混合）", example = "1")
    private List<String> sceneTypeList;

    @Schema(description = "内容类型：（1-文字；2-图片；3-系统回复；99-其他）", example = "1")
    private List<String> contentTypeList;

    @Schema(description = "消息内容")
    private String content;

    @Schema(description = "内容摘要（用于列表展示）")
    private String contentShort;

    @Schema(description = "意图识别置信度（0.00~1.00）")
    private BigDecimal intentConfidence;

    @Schema(description = "调用工具及结果")
    private List<ToolCallItem> toolCallList;

    @Schema(description = "群组id")
    private String groupId;

    @Schema(description = "消息发送时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "消息发送时间不能为空")
    private LocalDateTime messageTime;

}