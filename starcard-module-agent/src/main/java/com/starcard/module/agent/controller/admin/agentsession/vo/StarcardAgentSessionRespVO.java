package com.starcard.module.agent.controller.admin.agentsession.vo;

import com.starcard.module.agent.controller.app.agentmessage.vo.ToolCallItem;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;

@Schema(description = "管理后台 - 会话记录 Response VO")
@Data
@ExcelIgnoreUnannotated
public class StarcardAgentSessionRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "26013")
    @ExcelProperty("id")
    private Long id;

    @Schema(description = "session_id", requiredMode = Schema.RequiredMode.REQUIRED, example = "23986")
    @ExcelProperty("session_id")
    private String sessionId;

    @Schema(description = "场景类型（0-拒答；1-估价挂卖；2-找卡求购；3-最近成交价；4-PSA POP 查询；5-盲盒 Check List；6-组队平台；99-其他）", example = "2")
    @ExcelProperty("场景类型（0-拒答；1-估价挂卖；2-找卡求购；3-最近成交价；4-PSA POP 查询；5-盲盒 Check List；6-组队平台；99-其他）")
    private String sceneType;
    private List<String> sceneTypeList;

    @Schema(description = "是否中途切换了场景（1-是；0-否）")
    @ExcelProperty("是否中途切换了场景（1-是；0-否）")
    private Boolean sceneChanged;

    @Schema(description = "用户id", example = "20681")
    @ExcelProperty("用户id")
    private Long userId;

    @Schema(description = "用户昵称", example = "赵六")
    @ExcelProperty("用户昵称")
    private String userNickname;

    @Schema(description = "首条消息内容")
    @ExcelProperty("首条消息内容")
    private String firstMessage;

    @Schema(description = "首条消息类型（1-文字；2-图片；3-系统回复；99-其他）", example = "1")
    @ExcelProperty("首条消息类型（1-文字；2-图片；3-系统回复；99-其他）")
    private String firstMessageType;
    private List<String> firstMessageTypeList;

    @Schema(description = "AI 末条回复摘要（截取）")
    @ExcelProperty("AI 末条回复摘要（截取）")
    private String lastResponseSummary;

    @Schema(description = "调用工具及结果")
    @ExcelProperty("调用工具及结果")
    private String toolCalls;
    private List<ToolCallItem> toolCallList;


    @Schema(description = "最终状态（1-成功；2-失败；3-部分成功）", example = "2")
    @ExcelProperty("最终状态（1-成功；2-失败；3-部分成功）")
    private Integer status;

    @Schema(description = "失败原因（status=2 时填）", example = "不好")
    @ExcelProperty("失败原因（status=2 时填）")
    private String failureReason;

    @Schema(description = "会话开始时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("会话开始时间")
    private LocalDateTime sessionStartTime;

    @Schema(description = "会话结束时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("会话结束时间")
    private LocalDateTime sessionEndTime;

    @Schema(description = "会话内消息总条数（用户+AI）", example = "4387")
    @ExcelProperty("会话内消息总条数（用户+AI）")
    private Integer messageCount;

    @Schema(description = "客户端平台（1-whatsApp）")
    @ExcelProperty("客户端平台（1-whatsApp）")
    private Integer clientPlatform;

    @Schema(description = "群组id")
    @ExcelProperty("群组id")
    private String groupId;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}