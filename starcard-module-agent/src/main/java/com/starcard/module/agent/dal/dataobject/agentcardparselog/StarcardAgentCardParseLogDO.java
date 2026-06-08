package com.starcard.module.agent.dal.dataobject.agentcardparselog;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.starcard.framework.mybatis.core.dataobject.BaseDO;

/**
 * 卡牌解析日志 DO
 *
 * @author QiCheng.Wang
 */
@TableName("starcard_agent_card_parse_log")
@KeySequence("starcard_agent_card_parse_log_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StarcardAgentCardParseLogDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 标题
     */
    private String title;
    /**
     * 解析出来的json
     */
    private String titleJson;
    /**
     * 状态 (0-解析正常；1-解析失败)
     */
    private Integer status;
    /**
     * 是否处理 {@link com.starcard.framework.common.enums.CommonBoolEnum}
     */
    private Integer isHandle;
    /**
     * 来源平台
     */
    private String sourcePlatform;


}