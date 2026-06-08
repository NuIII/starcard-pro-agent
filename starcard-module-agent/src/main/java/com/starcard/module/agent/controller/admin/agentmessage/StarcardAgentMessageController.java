package com.starcard.module.agent.controller.admin.agentmessage;

import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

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

import com.starcard.module.agent.controller.admin.agentmessage.vo.*;
import com.starcard.module.agent.dal.dataobject.agentmessage.StarcardAgentMessageDO;
import com.starcard.module.agent.service.agentmessage.StarcardAgentMessageService;

@Tag(name = "管理后台 - 会话消息")
@RestController
@RequestMapping("/agent/starcard-agent-message")
@Validated
public class StarcardAgentMessageController {

    @Resource
    private StarcardAgentMessageService starcardAgentMessageService;

    @GetMapping("/get")
    @Operation(summary = "获得会话消息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('agent:starcard-agent-message:query')")
    public CommonResult<StarcardAgentMessageRespVO> getStarcardAgentMessage(@RequestParam("id") Long id) {
        StarcardAgentMessageDO starcardAgentMessage = starcardAgentMessageService.getStarcardAgentMessage(id);
        return success(BeanUtils.toBean(starcardAgentMessage, StarcardAgentMessageRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得会话消息分页")
    @PreAuthorize("@ss.hasPermission('agent:starcard-agent-message:query')")
    public CommonResult<PageResult<StarcardAgentMessageRespVO>> getStarcardAgentMessagePage(@Valid StarcardAgentMessagePageReqVO pageReqVO) {
        PageResult<StarcardAgentMessageDO> pageResult = starcardAgentMessageService.getStarcardAgentMessagePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, StarcardAgentMessageRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出会话消息 Excel")
    @PreAuthorize("@ss.hasPermission('agent:starcard-agent-message:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportStarcardAgentMessageExcel(@Valid StarcardAgentMessagePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<StarcardAgentMessageDO> list = starcardAgentMessageService.getStarcardAgentMessagePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "会话消息.xls", "数据", StarcardAgentMessageRespVO.class,
                        BeanUtils.toBean(list, StarcardAgentMessageRespVO.class));
    }

}