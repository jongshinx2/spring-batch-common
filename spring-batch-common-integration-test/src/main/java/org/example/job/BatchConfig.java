package org.example.job;

import jakarta.persistence.EntityManagerFactory;
import lombok.RequiredArgsConstructor;
import org.example.core.CustomJobBuilder;
import org.example.core.CustomStepBuilder;
import org.example.entity.Manufacture;
import org.example.entity.ManufactureBackup;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemWriter;
import org.springframework.batch.item.database.JpaItemWriter;
import org.springframework.batch.item.database.builder.JpaPagingItemReaderBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@RequiredArgsConstructor
@Configuration
public class BatchConfig {

    private final EntityManagerFactory entityManagerFactory;

    @Bean
    public Job sampleJob(CustomJobBuilder customJobBuilder, Step step) {
        return customJobBuilder.get("sampleJob")
                .start(step)
                .build();
    }

    @Bean
    public Step sampleStep(ItemReader<Manufacture> reader,
                           ItemProcessor<Manufacture, ManufactureBackup> processor,
                           ItemWriter<ManufactureBackup> writer,
                           CustomStepBuilder customStepBuilder) {
        return customStepBuilder.createJpaChunkStep("sampleStep", 100, Manufacture.class, ManufactureBackup.class)
                .reader(reader)
                .processor(processor)
                .writer(writer)
                .build();
    }

    @Bean
    public ItemReader<Manufacture> reader() {
        return new JpaPagingItemReaderBuilder<Manufacture>()
                .name("ManufactureReader")
                .entityManagerFactory(entityManagerFactory)
                .pageSize(100)
                .queryString("SELECT m FROM Manufacture m where price > 100")
                .build();
    }

    @Bean
    public ItemProcessor<Manufacture, ManufactureBackup> processor() {
        return ManufactureBackup::new;
    }

    @Bean
    public JpaItemWriter<ManufactureBackup> writer() {
        JpaItemWriter<ManufactureBackup> writer = new JpaItemWriter<>();
        writer.setEntityManagerFactory(entityManagerFactory);
        return writer;
    }
}
