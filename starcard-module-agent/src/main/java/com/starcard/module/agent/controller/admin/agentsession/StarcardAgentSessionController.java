package com.starcard.module.agent.controller.admin.agentsession;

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

import com.starcard.module.agent.controller.admin.agentsession.vo.*;
import com.starcard.module.agent.dal.dataobject.agentsession.StarcardAgentSessionDO;
import com.starcard.module.agent.service.agentsession.StarcardAgentSessionService;

@Tag(name = "管理后台 - 会话记录")
@RestController
@RequestMapping("/agent/starcard-agent-session")
@Validated
public class StarcardAgentSessionController {

    @Resource
    private StarcardAgentSessionService starcardAgentSessionService;


    @GetMapping("/get")
    @Operation(summary = "获得会话记录")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('agent:starcard-agent-session:query')")
    public CommonResult<StarcardAgentSessionRespVO> getStarcardAgentSession(@RequestParam("id") Long id) {
        StarcardAgentSessionDO starcardAgentSession = starcardAgentSessionService.getStarcardAgentSession(id);
        return success(BeanUtils.toBean(starcardAgentSession, StarcardAgentSessionRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得会话记录分页")
    @PreAuthorize("@ss.hasPermission('agent:starcard-agent-session:query')")
    public CommonResult<PageResult<StarcardAgentSessionRespVO>> getStarcardAgentSessionPage(@Valid StarcardAgentSessionPageReqVO pageReqVO) {
        PageResult<StarcardAgentSessionRespVO> pageResult = starcardAgentSessionService.getStarcardAgentSessionPage(pageReqVO);
        return success(pageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出会话记录 Excel")
    @PreAuthorize("@ss.hasPermission('agent:starcard-agent-session:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportStarcardAgentSessionExcel(@Valid StarcardAgentSessionPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<StarcardAgentSessionRespVO> list = starcardAgentSessionService.getStarcardAgentSessionPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "会话记录.xls", "数据", StarcardAgentSessionRespVO.class, list);
    }

}