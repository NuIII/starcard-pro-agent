package com.starcard.module.agent.framework.psa.core.client;

import com.starcard.module.agent.framework.psa.core.dto.PsaSearchReqDTO;
import com.starcard.module.agent.framework.psa.core.dto.PsaSearchRespDTO;

/**
 * PSA 客户端接口
 * <p>
 * 定义 PSA 评级存量查询的统一契约，不同数据源（Apify、PSA 官方等）实现此接口。
 *
 * @author 星卡
 */
public interface PsaClient {

    /**
     * 查询 PSA 评级存量
     *
     * @param request 查询参数（系列名称、证书编号等）
     * @return 评级存量结果
     */
    PsaSearchRespDTO search(PsaSearchReqDTO request);

}
