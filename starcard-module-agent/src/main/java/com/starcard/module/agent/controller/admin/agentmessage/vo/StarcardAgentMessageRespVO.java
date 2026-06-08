package com.starcard.module.agent.controller.admin.agentmessage.vo;

import com.starcard.module.agent.controller.app.agentmessage.vo.ToolCallItem;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;

@Schema(description = "管理后台 - 会话消息 Response VO")
@Data
@ExcelIgnoreUnannotated
public class StarcardAgentMessageRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "3062")
    @ExcelProperty("id")
    private Long id;

    @Schema(description = "message_id", requiredMode = Schema.RequiredMode.REQUIRED, example = "615")
    @ExcelProperty("message_id")
    private String messageId;

    @Schema(description = "session_id", requiredMode = Schema.RequiredMode.REQUIRED, example = "3332")
    @ExcelProperty("session_id")
    private String sessionId;

    @Schema(description = "发送者角色（1-user；2-assistant）")
    @ExcelProperty("发送者角色（1-user；2-assistant）")
    private Integer role;

    @Schema(description = "用户id（role=1时有值）", example = "1550")
    @ExcelProperty("用户id（role=1时有值）")
    private Long userId;

    @Schema(description = "场景类型（0-拒答；1-估价挂卖；2-找卡求购；3-最近成交价；4-PSA POP 查询；5-盲盒 Check List；6-组队平台；99-其他）", example = "1")
    @ExcelProperty("场景类型（0-拒答；1-估价挂卖；2-找卡求购；3-最近成交价；4-PSA POP 查询；5-盲盒 Check List；6-组队平台；99-其他）")
    private String sceneType;
    private List<String> sceneTypeList;

    @Schema(description = "内容类型：（1-文字；2-图片；3-系统回复；99-其他）", example = "1")
    @ExcelProperty("内容类型：（1-文字；2-图片；3-系统回复；99-其他）")
    private String contentType;
    private List<String> contentTypeList;

    @Schema(description = "消息内容")
    @ExcelProperty("消息内容")
    private String content;

    @Schema(description = "内容摘要（用于列表展示）")
    @ExcelProperty("内容摘要（用于列表展示）")
    private String contentShort;

    @Schema(description = "意图识别置信度（0.00~1.00）")
    @ExcelProperty("意图识别置信度（0.00~1.00）")
    private BigDecimal intentConfidence;

    @Schema(description = "调用工具及结果")
    @ExcelProperty("调用工具及结果")
    private String toolCalls;
    private List<ToolCallItem> toolCallList;

    @Schema(description = "消息发送时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("消息发送时间")
    private LocalDateTime messageTime;

    @Schema(description = "群组id")
    @ExcelProperty("群组id")
    private String groupId;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}