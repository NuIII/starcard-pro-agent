package com.starcard.module.agent.controller.app.agentsearch;

import cn.hutool.core.util.StrUtil;
import com.starcard.framework.common.pojo.CommonResult;
import com.starcard.module.agent.framework.psa.core.client.PsaClient;
import com.starcard.module.agent.framework.psa.core.dto.PsaSearchReqDTO;
import com.starcard.module.agent.framework.psa.core.dto.PsaSearchRespDTO;
import com.starcard.module.agent.service.agentconfigpsa.StarcardAgentPsaConfigService;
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

@Tag(name = "APP - PSA 评级存量查询")
@RestController
@RequestMapping("/agent/psa")
@Validated
public class AppStarcardPsaController {

    @Resource
    private StarcardAgentPsaConfigService psaConfigService;

    @PermitAll
    @GetMapping("/search")
    @Operation(summary = "按系列名称查询 PSA 存量")
    @Parameter(name = "setName", description = "系列名称", required = true, example = "Surging Sparks")
    @Parameter(name = "configId", description = "PSA 配置编号，不传则使用主配置", example = "1")
    public CommonResult<PsaSearchRespDTO> searchBySetName(@RequestParam(value = "setName", required = false) String setName,
                                                          @RequestParam(value = "certNumber") String certNumber,
                                                          @RequestParam(value = "configId", required = false) Long configId) {
        if (StrUtil.isEmpty(certNumber)) {
            return success(null);
        }
        PsaSearchReqDTO req = new PsaSearchReqDTO();
        req.setCertNumber(certNumber);
        PsaClient client =  (configId != null ? psaConfigService.getPsaClient(configId)
                : psaConfigService.getMasterPsaClient());
        return success(client.search(req));
    }

}
