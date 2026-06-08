package com.starcard.module.agent.controller.admin.agentcardextpokemon;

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

import com.starcard.module.agent.controller.admin.agentcardextpokemon.vo.*;
import com.starcard.module.agent.dal.dataobject.agentcardextpokemon.StarcardAgentCardExtPokemonDO;
import com.starcard.module.agent.service.agentcardextpokemon.StarcardAgentCardExtPokemonService;

@Tag(name = "管理后台 - 卡牌宝可梦扩展")
@RestController
@RequestMapping("/agent/starcard-agent-card-ext-pokemon")
@Validated
public class StarcardAgentCardExtPokemonController {

    @Resource
    private StarcardAgentCardExtPokemonService starcardAgentCardExtPokemonService;

    @GetMapping("/get")
    @Operation(summary = "获得卡牌宝可梦扩展")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<StarcardAgentCardExtPokemonRespVO> getStarcardAgentCardExtPokemon(@RequestParam("id") Long id) {
        StarcardAgentCardExtPokemonDO starcardAgentCardExtPokemon = starcardAgentCardExtPokemonService.getStarcardAgentCardExtPokemon(id);
        return success(BeanUtils.toBean(starcardAgentCardExtPokemon, StarcardAgentCardExtPokemonRespVO.class));
    }

}