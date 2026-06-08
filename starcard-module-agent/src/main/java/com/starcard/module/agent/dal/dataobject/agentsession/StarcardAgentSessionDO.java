package com.starcard.module.agent.dal.dataobject.agentsession;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.starcard.framework.mybatis.core.dataobject.BaseDO;

/**
 * 会话记录 DO
 *
 * @author QiCheng.Wang
 */
@TableName("starcard_agent_session")
@KeySequence("starcard_agent_session_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StarcardAgentSessionDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * session_id
     */
    private String sessionId;
    /**
     * 场景类型（0-拒答；1-估价挂卖；2-找卡求购；3-最近成交价；4-PSA POP 查询；5-盲盒 Check List；6-组队平台；99-其他）
     */
    private String sceneType;
    /**
     * 是否中途切换了场景（1-是；0-否）
     */
    private Boolean sceneChanged;
    /**
     * 用户id
     */
    private Long userId;
    /**
     * 用户昵称
     */
    private String userNickname;
    /**
     * 首条消息内容
     */
    private String firstMessage;
    /**
     * 首条消息类型（1-文字；2-图片；3-系统回复；99-其他）
     */
    private String firstMessageType;
    /**
     * AI 末条回复摘要（截取）
     */
    private String lastResponseSummary;
    /**
     * 调用工具及结果
     */
    private String toolCalls;
    /**
     * 最终状态（1-成功；2-失败；3-部分成功）
     */
    private Integer status;
    /**
     * 失败原因（status=2 时填）
     */
    private String failureReason;
    /**
     * 会话开始时间
     */
    private LocalDateTime sessionStartTime;
    /**
     * 会话结束时间
     */
    private LocalDateTime sessionEndTime;
    /**
     * 会话内消息总条数（用户+AI）
     */
    private Integer messageCount;
    /**
     * 客户端平台（1-whatsApp）
     */
    private Integer clientPlatform;
    /**
     * 群组id
     */
    private String groupId;


}