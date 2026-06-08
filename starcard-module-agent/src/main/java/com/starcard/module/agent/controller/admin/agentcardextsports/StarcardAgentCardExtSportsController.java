package com.starcard.module.agent.controller.admin.agentcardextsports;

import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import jakarta.validation.constraints.*;
import jakarta.validation.*;
import jakarta.servlet.http.*;
import java.util.*;
import java.io.IOException;

import com.starcard.framework.common.pojo.PageParam;
import com.starcard.framework.common.pojo.PageResult;
import com.starcard.framework.common.pojo.CommonResult;
import com.starcard.framework.common.util.object.BeanUtils;
import static com.starcard.framework.common.pojo.CommonResult.success;

import com.starcard.framework.excel.core.util.ExcelUtils;

import com.starcard.framework.apilog.core.annotation.ApiAccessLog;
import static com.starcard.framework.apilog.core.enums.OperateTypeEnum.*;

import com.starcard.module.agent.controller.admin.agentcardextsports.vo.*;
import com.starcard.module.agent.dal.dataobject.agentcardextsports.StarcardAgentCardExtSportsDO;
import com.starcard.module.agent.service.agentcardextsports.StarcardAgentCardExtSportsService;

@Tag(name = "管理后台 - 卡牌球星卡扩展")
@RestController
@RequestMapping("/agent/starcard-agent-card-ext-sports")
@Validated
public class StarcardAgentCardExtSportsController {

    @Resource
    private StarcardAgentCardExtSportsService starcardAgentCardExtSportsService;

    @GetMapping("/get")
    @Operation(summary = "获得卡牌球星卡扩展")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<StarcardAgentCardExtSportsRespVO> getStarcardAgentCardExtSports(@RequestParam("id") Long id) {
        StarcardAgentCardExtSportsDO starcardAgentCardExtSports = starcardAgentCardExtSportsService.getStarcardAgentCardExtSports(id);
        return success(BeanUtils.toBean(starcardAgentCardExtSports, StarcardAgentCardExtSportsRespVO.class));
    }


}