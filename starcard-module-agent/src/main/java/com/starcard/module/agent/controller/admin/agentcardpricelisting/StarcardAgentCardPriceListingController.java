package com.starcard.module.agent.controller.admin.agentcardpricelisting;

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

import com.starcard.module.agent.controller.admin.agentcardpricelisting.vo.*;
import com.starcard.module.agent.dal.dataobject.agentcardpricelisting.StarcardAgentCardPriceListingDO;
import com.starcard.module.agent.service.agentcardpricelisting.StarcardAgentCardPriceListingService;

@Tag(name = "管理后台 - 卡牌在售价格")
@RestController
@RequestMapping("/agent/starcard-agent-card-price-listing")
@Validated
public class StarcardAgentCardPriceListingController {

    @Resource
    private StarcardAgentCardPriceListingService starcardAgentCardPriceListingService;

    @GetMapping("/get")
    @Operation(summary = "获得卡牌在售价格")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('agent:starcard-agent-card-price-listing:query')")
    public CommonResult<StarcardAgentCardPriceListingRespVO> getStarcardAgentCardPriceListing(@RequestParam("id") Long id) {
        StarcardAgentCardPriceListingDO starcardAgentCardPriceListing = starcardAgentCardPriceListingService.getStarcardAgentCardPriceListing(id);
        return success(BeanUtils.toBean(starcardAgentCardPriceListing, StarcardAgentCardPriceListingRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得卡牌在售价格分页")
    @PreAuthorize("@ss.hasPermission('agent:starcard-agent-card-price-listing:query')")
    public CommonResult<PageResult<StarcardAgentCardPriceListingRespVO>> getStarcardAgentCardPriceListingPage(@Valid StarcardAgentCardPriceListingPageReqVO pageReqVO) {
        PageResult<StarcardAgentCardPriceListingRespVO> pageResult = starcardAgentCardPriceListingService.getStarcardAgentCardPriceListingPage(pageReqVO);
        return success(pageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出卡牌在售价格 Excel")
    @PreAuthorize("@ss.hasPermission('agent:starcard-agent-card-price-listing:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportStarcardAgentCardPriceListingExcel(@Valid StarcardAgentCardPriceListingPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<StarcardAgentCardPriceListingRespVO> list = starcardAgentCardPriceListingService.getStarcardAgentCardPriceListingPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "卡牌在售价格.xls", "数据", StarcardAgentCardPriceListingRespVO.class, list);
    }

}