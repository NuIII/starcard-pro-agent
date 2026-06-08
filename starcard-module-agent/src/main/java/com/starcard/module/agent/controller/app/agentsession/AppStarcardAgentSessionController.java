package com.starcard.module.agent.controller.app.agentsession;

import com.starcard.framework.common.pojo.CommonResult;
import com.starcard.module.agent.controller.app.agentsession.vo.AppStarcardAgentSessionEndReqVO;
import com.starcard.module.agent.service.agentsession.StarcardAgentSessionService;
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

@Tag(name = "APP - 会话记录")
@RestController
@RequestMapping("/agent/starcard-agent-session")
@Validated
public class AppStarcardAgentSessionController {

    @Resource
    private StarcardAgentSessionService starcardAgentSessionService;

    @PermitAll
    @PostMapping("/end")
    @Operation(summary = "结束会话")
    public CommonResult<Integer> endStarcardAgentSession(@Valid @RequestBody AppStarcardAgentSessionEndReqVO reqVO) {
        return success(starcardAgentSessionService.endStarcardAgentSession(reqVO));
    }


}