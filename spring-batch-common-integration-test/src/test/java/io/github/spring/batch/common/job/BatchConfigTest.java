package io.github.spring.batch.common.job;

import io.github.spring.batch.common.TestBatchConfig;
import io.github.spring.batch.common.entity.Manufacture;
import io.github.spring.batch.common.entity.ManufactureBackup;
import io.github.spring.batch.common.entity.ManufactureBackupRepository;
import io.github.spring.batch.common.entity.ManufactureRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.batch.core.BatchStatus;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.test.JobLauncherTestUtils;
import org.springframework.batch.test.context.SpringBatchTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(SpringExtension.class)
@SpringBootTest(classes = {BatchConfig.class, TestBatchConfig.class})
@SpringBatchTest
class BatchConfigTest {
    public static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    @Autowired
    private ManufactureRepository manufactureRepository;

    @Autowired
    private ManufactureBackupRepository manufactureBackupRepository;

    @SuppressWarnings("SpringJavaInjectionPointsAutowiringInspection")
    @Autowired
    private JobLauncherTestUtils jobLauncherTestUtils;

    @AfterEach
    public void after() {
        manufactureRepository.deleteAll();
        manufactureBackupRepository.deleteAll();
    }

    @Test
    public void backup으로_이동() throws Exception {
        //given
        LocalDate txDate = LocalDate.of(2026,1,13);
        String name = "a";
        long expected1 = 1000;
        long expected2 = 2000;
        manufactureRepository.save(new Manufacture(name, expected1));
        manufactureRepository.save(new Manufacture(name, expected2));

        JobParameters jobParameters = new JobParametersBuilder()
                .addString("txDate", txDate.format(FORMATTER))
                .addString("time", String.valueOf(System.currentTimeMillis()))
                .toJobParameters();

        //when
        JobExecution jobExecution = jobLauncherTestUtils.launchJob(jobParameters);

        //then
        assertThat(jobExecution.getStatus()).isEqualTo(BatchStatus.COMPLETED);
        List<ManufactureBackup> backups = manufactureBackupRepository.findAll();
        assertThat(backups.size()).isEqualTo(2);
        assertThat(backups.get(0).getPrice()).isEqualTo(expected1);
        assertThat(backups.get(1).getPrice()).isEqualTo(expected2);

    }

}