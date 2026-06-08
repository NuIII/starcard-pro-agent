package com.starcard.framework.idempotent.config;

import com.starcard.framework.idempotent.core.aop.IdempotentAspect;
import com.starcard.framework.idempotent.core.keyresolver.impl.DefaultIdempotentKeyResolver;
import com.starcard.framework.idempotent.core.keyresolver.impl.ExpressionIdempotentKeyResolver;
import com.starcard.framework.idempotent.core.keyresolver.IdempotentKeyResolver;
import com.starcard.framework.idempotent.core.keyresolver.impl.UserIdempotentKeyResolver;
import com.starcard.framework.idempotent.core.redis.IdempotentRedisDAO;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import com.starcard.framework.redis.config.StarcardRedisAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.data.redis.core.StringRedisTemplate;

import java.util.List;

@AutoConfiguration(after = StarcardRedisAutoConfiguration.class)
public class StarcardIdempotentConfiguration {

    @Bean
    public IdempotentAspect idempotentAspect(List<IdempotentKeyResolver> keyResolvers, IdempotentRedisDAO idempotentRedisDAO) {
        return new IdempotentAspect(keyResolvers, idempotentRedisDAO);
    }

    @Bean
    public IdempotentRedisDAO idempotentRedisDAO(StringRedisTemplate stringRedisTemplate) {
        return new IdempotentRedisDAO(stringRedisTemplate);
    }

    // ========== 各种 IdempotentKeyResolver Bean ==========

    @Bean
    public DefaultIdempotentKeyResolver defaultIdempotentKeyResolver() {
        return new DefaultIdempotentKeyResolver();
    }

    @Bean
    public UserIdempotentKeyResolver userIdempotentKeyResolver() {
        return new UserIdempotentKeyResolver();
    }

    @Bean
    public ExpressionIdempotentKeyResolver expressionIdempotentKeyResolver() {
        return new ExpressionIdempotentKeyResolver();
    }

}
