package com.starcard.module.agent.dal.dataobject.agentmessage;

import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.starcard.framework.mybatis.core.dataobject.BaseDO;

/**
 * 会话消息 DO
 *
 * @author QiCheng.Wang
 */
@TableName("starcard_agent_message")
@KeySequence("starcard_agent_message_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StarcardAgentMessageDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * message_id
     */
    private String messageId;
    /**
     * session_id
     */
    private String sessionId;
    /**
     * 发送者角色（1-user；2-assistant）
     */
    private Integer role;
    /**
     * 用户id（role=1时有值）
     */
    private Long userId;
    private String userNickname;
    /**
     * 场景类型（0-拒答；1-估价挂卖；2-找卡求购；3-最近成交价；4-PSA POP 查询；5-盲盒 Check List；6-组队平台；99-其他）
     */
    private String sceneType;
    /**
     * 内容类型：（1-文字；2-图片；3-系统回复；99-其他）
     */
    private String contentType;
    /**
     * 消息内容
     */
    private String content;
    /**
     * 内容摘要（用于列表展示）
     */
    private String contentShort;
    /**
     * 意图识别置信度（0.00~1.00）
     */
    private BigDecimal intentConfidence;
    /**
     * 调用工具及结果
     */
    private String toolCalls;
    /**
     * 消息发送时间
     */
    private LocalDateTime messageTime;
    /**
     * 群组id
     */
    private String groupId;


}