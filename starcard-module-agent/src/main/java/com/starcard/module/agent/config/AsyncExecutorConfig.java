package com.starcard.module.agent.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

/**
 * 异步线程池配置
 */
@Configuration
@EnableAsync
public class AsyncExecutorConfig {
    private static final int CPU_CORES = Runtime.getRuntime().availableProcessors();

    @Bean("asyncExecutor")
    public ThreadPoolTaskExecutor asyncExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();

        // ========== 核心参数优化（IO密集型任务） ==========
        // 1. 核心线程数：CPU核心数 * 2（IO密集型任务最佳实践）
        executor.setCorePoolSize(CPU_CORES * 2);
        // 2. 最大线程数：CPU核心数 * 4（避免线程过多导致上下文切换）
        executor.setMaxPoolSize(CPU_CORES * 4);
        // 3. 队列容量：核心线程数 * 10（IO密集型任务队列不宜过大，避免任务堆积）
        executor.setQueueCapacity(CPU_CORES * 10);
        // 4. 线程空闲超时：30秒（缩短空闲时间，释放资源）
        executor.setKeepAliveSeconds(30);

        // ========== 通用配置（保持规范） ==========
        // 线程名称前缀（便于日志排查）
        executor.setThreadNamePrefix("async-starcard-agent-service-");
        // 拒绝策略：调用线程执行（避免任务丢失，适合核心业务）
        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());
        // 核心线程是否允许超时（空闲时释放核心线程，减少资源占用）
        executor.setAllowCoreThreadTimeOut(true);
        // 任务执行完后关闭线程池（优雅停机）
        executor.setWaitForTasksToCompleteOnShutdown(true);
        // 优雅停机超时时间（避免无限等待）
        executor.setAwaitTerminationSeconds(60);

        executor.initialize();
        return executor;
    }
}