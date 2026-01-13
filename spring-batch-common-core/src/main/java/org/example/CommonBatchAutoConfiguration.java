package org.example;

import org.example.core.CustomJobBuilder;
import org.example.core.CustomStepBuilder;
import org.example.core.GlobalJobListener;
import org.springframework.batch.core.JobExecutionListener;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.boot.autoconfigure.AutoConfigureAfter;
import org.springframework.boot.autoconfigure.batch.BatchAutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

@AutoConfigureAfter(BatchAutoConfiguration.class)
@ConditionalOnBean(JobRepository.class)
@Configuration
public class CommonBatchAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public JobExecutionListener jobExecutionListener() {
        return new GlobalJobListener();
    }

    @Bean
    @ConditionalOnMissingBean
    public CustomJobBuilder customJobBuilder(JobRepository jobRepository,
                                             JobExecutionListener jobExecutionListener) {
        return new CustomJobBuilder(jobRepository, jobExecutionListener);
    }

    @Bean
    @ConditionalOnMissingBean
    public CustomStepBuilder customStepBuilder(JobRepository jobRepository,
                                               PlatformTransactionManager jpaTransactionManager,
                                               PlatformTransactionManager jdbcTransactionManager) {
        return new CustomStepBuilder(jobRepository, jpaTransactionManager, jdbcTransactionManager);
    }

}
