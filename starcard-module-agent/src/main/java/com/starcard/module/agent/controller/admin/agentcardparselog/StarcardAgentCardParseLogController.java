package com.starcard.module.agent.controller.admin.agentcardparselog;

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

import com.starcard.module.agent.controller.admin.agentcardparselog.vo.*;
import com.starcard.module.agent.dal.dataobject.agentcardparselog.StarcardAgentCardParseLogDO;
import com.starcard.module.agent.service.agentcardparselog.StarcardAgentCardParseLogService;

@Tag(name = "管理后台 - 卡牌解析日志")
@RestController
@RequestMapping("/agent/starcard-agent-card-parse-log")
@Validated
public class StarcardAgentCardParseLogController {

    @Resource
    private StarcardAgentCardParseLogService starcardAgentCardParseLogService;


    @PutMapping("/update")
    @Operation(summary = "更新卡牌解析日志")
    @PreAuthorize("@ss.hasPermission('agent:starcard-agent-card-parse-log:update')")
    public CommonResult<Boolean> updateStarcardAgentCardParseLog(@Valid @RequestBody StarcardAgentCardParseLogSaveReqVO updateReqVO) {
        starcardAgentCardParseLogService.updateStarcardAgentCardParseLog(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除卡牌解析日志")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('agent:starcard-agent-card-parse-log:delete')")
    public CommonResult<Boolean> deleteStarcardAgentCardParseLog(@RequestParam("id") Long id) {
        starcardAgentCardParseLogService.deleteStarcardAgentCardParseLog(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除卡牌解析日志")
                @PreAuthorize("@ss.hasPermission('agent:starcard-agent-card-parse-log:delete')")
    public CommonResult<Boolean> deleteStarcardAgentCardParseLogList(@RequestParam("ids") List<Long> ids) {
        starcardAgentCardParseLogService.deleteStarcardAgentCardParseLogListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得卡牌解析日志")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('agent:starcard-agent-card-parse-log:query')")
    public CommonResult<StarcardAgentCardParseLogRespVO> getStarcardAgentCardParseLog(@RequestParam("id") Long id) {
        StarcardAgentCardParseLogDO starcardAgentCardParseLog = starcardAgentCardParseLogService.getStarcardAgentCardParseLog(id);
        return success(BeanUtils.toBean(starcardAgentCardParseLog, StarcardAgentCardParseLogRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得卡牌解析日志分页")
    @PreAuthorize("@ss.hasPermission('agent:starcard-agent-card-parse-log:query')")
    public CommonResult<PageResult<StarcardAgentCardParseLogRespVO>> getStarcardAgentCardParseLogPage(@Valid StarcardAgentCardParseLogPageReqVO pageReqVO) {
        PageResult<StarcardAgentCardParseLogDO> pageResult = starcardAgentCardParseLogService.getStarcardAgentCardParseLogPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, StarcardAgentCardParseLogRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出卡牌解析日志 Excel")
    @PreAuthorize("@ss.hasPermission('agent:starcard-agent-card-parse-log:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportStarcardAgentCardParseLogExcel(@Valid StarcardAgentCardParseLogPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<StarcardAgentCardParseLogDO> list = starcardAgentCardParseLogService.getStarcardAgentCardParseLogPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "卡牌解析日志.xls", "数据", StarcardAgentCardParseLogRespVO.class,
                        BeanUtils.toBean(list, StarcardAgentCardParseLogRespVO.class));
    }

}