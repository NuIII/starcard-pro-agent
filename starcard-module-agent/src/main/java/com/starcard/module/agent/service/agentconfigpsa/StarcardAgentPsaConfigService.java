package com.starcard.module.agent.service.agentconfigpsa;

import com.starcard.module.agent.framework.psa.core.client.PsaClient;

/**
 * PSA 配置 Service 接口
 *
 * @author 星卡
 */
public interface StarcardAgentPsaConfigService {

    PsaClient getPsaClient(Long id);

    PsaClient getMasterPsaClient();

}
