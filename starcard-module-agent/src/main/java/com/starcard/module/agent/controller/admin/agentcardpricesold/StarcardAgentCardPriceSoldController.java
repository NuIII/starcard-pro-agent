package com.starcard.module.agent.controller.admin.agentcardpricesold;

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

import com.starcard.module.agent.controller.admin.agentcardpricesold.vo.*;
import com.starcard.module.agent.dal.dataobject.agentcardpricesold.StarcardAgentCardPriceSoldDO;
import com.starcard.module.agent.service.agentcardpricesold.StarcardAgentCardPriceSoldService;

@Tag(name = "管理后台 - 卡牌已售价格")
@RestController
@RequestMapping("/agent/starcard-agent-card-price-sold")
@Validated
public class StarcardAgentCardPriceSoldController {

    @Resource
    private StarcardAgentCardPriceSoldService starcardAgentCardPriceSoldService;

    @GetMapping("/get")
    @Operation(summary = "获得卡牌已售价格")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('agent:starcard-agent-card-price-sold:query')")
    public CommonResult<StarcardAgentCardPriceSoldRespVO> getStarcardAgentCardPriceSold(@RequestParam("id") Long id) {
        StarcardAgentCardPriceSoldDO starcardAgentCardPriceSold = starcardAgentCardPriceSoldService.getStarcardAgentCardPriceSold(id);
        return success(BeanUtils.toBean(starcardAgentCardPriceSold, StarcardAgentCardPriceSoldRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得卡牌已售价格分页")
    @PreAuthorize("@ss.hasPermission('agent:starcard-agent-card-price-sold:query')")
    public CommonResult<PageResult<StarcardAgentCardPriceSoldRespVO>> getStarcardAgentCardPriceSoldPage(@Valid StarcardAgentCardPriceSoldPageReqVO pageReqVO) {
        PageResult<StarcardAgentCardPriceSoldDO> pageResult = starcardAgentCardPriceSoldService.getStarcardAgentCardPriceSoldPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, StarcardAgentCardPriceSoldRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出卡牌已售价格 Excel")
    @PreAuthorize("@ss.hasPermission('agent:starcard-agent-card-price-sold:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportStarcardAgentCardPriceSoldExcel(@Valid StarcardAgentCardPriceSoldPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<StarcardAgentCardPriceSoldDO> list = starcardAgentCardPriceSoldService.getStarcardAgentCardPriceSoldPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "卡牌已售价格.xls", "数据", StarcardAgentCardPriceSoldRespVO.class,
                        BeanUtils.toBean(list, StarcardAgentCardPriceSoldRespVO.class));
    }

}