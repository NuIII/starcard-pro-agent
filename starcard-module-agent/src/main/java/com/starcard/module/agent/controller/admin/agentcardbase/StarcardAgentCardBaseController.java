package com.starcard.module.agent.controller.admin.agentcardbase;

import com.starcard.framework.common.pojo.CommonResult;
import com.starcard.framework.common.pojo.PageResult;
import com.starcard.framework.common.util.object.BeanUtils;
import com.starcard.module.agent.controller.admin.agentcardbase.vo.StarcardAgentCardBasePageReqVO;
import com.starcard.module.agent.controller.admin.agentcardbase.vo.StarcardAgentCardBaseRespVO;
import com.starcard.module.agent.dal.dataobject.agentcardbase.StarcardAgentCardBaseDO;
import com.starcard.module.agent.service.agentcardbase.StarcardAgentCardBaseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static com.starcard.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 卡牌基础主")
@RestController
@RequestMapping("/agent/starcard-agent-card-base")
@Validated
public class StarcardAgentCardBaseController {

    @Resource
    private StarcardAgentCardBaseService starcardAgentCardBaseService;

    @GetMapping("/page")
    @Operation(summary = "获得卡牌分页")
    @PreAuthorize("@ss.hasPermission('agent:starcard-agent-card-base:query')")
    public CommonResult<PageResult<StarcardAgentCardBaseRespVO>> getStarcardAgentCardExtPokemonPage(@Valid StarcardAgentCardBasePageReqVO pageReqVO) {
        PageResult<StarcardAgentCardBaseRespVO> pageResult = starcardAgentCardBaseService.getStarcardAgentCardBasePage(pageReqVO);
        return success(pageResult);
    }


}