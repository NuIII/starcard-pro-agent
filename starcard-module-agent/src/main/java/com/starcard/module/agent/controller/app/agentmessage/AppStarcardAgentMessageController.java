package com.starcard.module.agent.controller.app.agentmessage;

import com.starcard.framework.common.pojo.CommonResult;
import com.starcard.module.agent.controller.app.agentmessage.vo.AppStarcardAgentMessageSaveReqVO;
import com.starcard.module.agent.service.agentmessage.StarcardAgentMessageService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static com.starcard.framework.common.pojo.CommonResult.success;

@Tag(name = "APP - 会话消息")
@RestController
@RequestMapping("/agent/starcard-agent-message")
@Validated
public class AppStarcardAgentMessageController {

    @Resource
    private StarcardAgentMessageService starcardAgentMessageService;

    @PermitAll
    @PostMapping("/create")
    @Operation(summary = "创建会话消息")
    public CommonResult<Long> createStarcardAgentMessage(@Valid @RequestBody AppStarcardAgentMessageSaveReqVO createReqVO) {
        return success(starcardAgentMessageService.createStarcardAgentMessage(createReqVO));
    }


}