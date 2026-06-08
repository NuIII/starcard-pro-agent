package com.starcard.module.agent.controller.app.agentsearch;

import com.starcard.module.agent.controller.app.agentsearch.vo.AppStarcardAgentDataGoldinPageReqVO;
import com.starcard.module.agent.controller.app.agentsearch.vo.AppStarcardAgentDataGoldinRespVO;
import jakarta.annotation.security.PermitAll;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;

import jakarta.validation.*;

import com.starcard.framework.common.pojo.PageResult;
import com.starcard.framework.common.pojo.CommonResult;
import static com.starcard.framework.common.pojo.CommonResult.success;

import com.starcard.module.agent.service.agentdatagoldin.StarcardAgentDataGoldinService;

@Tag(name = "APP - Goldin 数据查询")
@RestController
@RequestMapping("/agent/starcard-agent-data-goldin")
@Validated
public class AppStarcardAgentDataGoldinController {

    @Resource
    private StarcardAgentDataGoldinService starcardAgentDataGoldinService;


    @PermitAll
    @GetMapping("/page")
    @Operation(summary = "Goldin 数据查询")
    public CommonResult<PageResult<AppStarcardAgentDataGoldinRespVO>> getStarcardAgentDataGoldinPage(@Valid AppStarcardAgentDataGoldinPageReqVO pageReqVO) {
        return success(starcardAgentDataGoldinService.getStarcardAgentDataGoldinPageVO(pageReqVO));
    }

    @PostMapping("/sync")
    @Operation(summary = "从 Goldin API 同步数据")
    public CommonResult<String> syncDataFromGoldin() {
        String result = starcardAgentDataGoldinService.syncDataFromGoldin();
        return success(result);
    }

    @PermitAll
    @PostMapping("/reprocess")
    @Operation(summary = "重新处理所有 Goldin 数据（流式查询后入卡牌库）")
    public CommonResult<String> reprocessGoldinData() {
        starcardAgentDataGoldinService.reprocessGoldinData();
        return success("reprocess done");
    }


}