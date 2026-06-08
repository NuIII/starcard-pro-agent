package com.starcard.module.agent.job.agentdatagoldin;

import com.starcard.framework.quartz.core.handler.JobHandler;
import com.starcard.module.agent.service.agentdatagoldin.StarcardAgentDataGoldinService;
import org.springframework.stereotype.Component;
import jakarta.annotation.Resource;

/**
 * Goldin 数据同步 Job
 *
 * 每月同步一次 Goldin 拍卖数据到本地数据库
 */
@Component
public class StarcardAgentDataGoldinSyncJob implements JobHandler {

    @Resource
    private StarcardAgentDataGoldinService starcardAgentDataGoldinService;

    @Override
    public String execute(String param) {
        return starcardAgentDataGoldinService.syncDataFromGoldin();
    }

}
