package io.github.spring.batch.common;

import io.github.spring.batch.common.core.CommonBatchAutoConfiguration;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

@Configuration
@EnableAutoConfiguration
@Import({CommonBatchAutoConfiguration.class})
public class TestBatchConfig {
}
