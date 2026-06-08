package com.starcard.module.agent.controller.app.agentsearch;

import com.starcard.framework.common.pojo.CommonResult;
import com.starcard.module.agent.framework.ebaysold.core.dto.EbaySoldSearchRespDTO;
import com.starcard.module.agent.service.agentconfigebaysold.StarcardAgentEbaySoldConfigService;
import com.starcard.module.agent.service.agentconfigebaysold.StarcardAgentEbaySoldService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import static com.starcard.framework.common.pojo.CommonResult.success;

@Tag(name = "APP - eBay Sold 搜索")
@RestController
@RequestMapping("/agent/ebaysold")
@Validated
public class AppStarcardEbaySoldSearchController {

    @Resource
    private StarcardAgentEbaySoldService starcardAgentEbaySoldService;

    @PermitAll
    @GetMapping("/search")
    @Operation(summary = "搜索已售商品")
    @Parameter(name = "keyword", description = "搜索关键词", required = true, example = "iPhone 15")
    @Parameter(name = "configId", description = "平台配置编号，不传则使用主配置", required = false, example = "1")
    public CommonResult<EbaySoldSearchRespDTO> search(@RequestParam("keyword") String keyword,
                                                      @RequestParam(value = "configId", required = false) Long configId) {
        EbaySoldSearchRespDTO result = starcardAgentEbaySoldService.search(configId, keyword);
        return success(result);
    }

}
