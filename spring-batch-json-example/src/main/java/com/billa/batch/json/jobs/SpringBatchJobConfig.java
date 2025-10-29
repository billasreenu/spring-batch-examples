package com.billa.batch.json.jobs;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.json.JacksonJsonObjectMarshaller;
import org.springframework.batch.item.json.JacksonJsonObjectReader;
import org.springframework.batch.item.json.JsonFileItemWriter;
import org.springframework.batch.item.json.JsonItemReader;
import org.springframework.batch.item.json.builder.JsonFileItemWriterBuilder;
import org.springframework.batch.item.json.builder.JsonItemReaderBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.FileSystemResource;
import org.springframework.transaction.PlatformTransactionManager;

import com.billa.batch.json.vo.UserItemVO;
import com.fasterxml.jackson.databind.ObjectMapper;

@Configuration
public class SpringBatchJobConfig {

	@Bean
	Job job(Step jsonstep, JobRepository jobRepository) {

		var builder = new JobBuilder("json-job", jobRepository);
		return builder.start(jsonstep).build();
	}

	@Bean
	public Step jsonstep(JsonItemReader<UserItemVO> reader, JsonFileItemWriter<UserItemVO> writer,
			JobRepository jobRepository, PlatformTransactionManager transactionManager) {

		var builder = new StepBuilder("json-step", jobRepository);
		return builder.<UserItemVO, UserItemVO>chunk(1, transactionManager).reader(reader)
				.processor(jsonItemProcessor()).writer(writer).build();
	}

	@Bean
	@StepScope
	public JsonItemReader<UserItemVO> jsonItemReader() {
		ObjectMapper objectMapper = new ObjectMapper();

		return new JsonItemReaderBuilder<UserItemVO>().jsonObjectReader(new JacksonJsonObjectReader<>(UserItemVO.class))
				.resource(new ClassPathResource("input-data.json")).name("jsonItemReader").build();
	}

	@Bean
	public ItemProcessor<UserItemVO, UserItemVO> jsonItemProcessor() {
		return user -> {
			// Process user if needed
			System.out.println("" + user.getId() + " " + user.getName());
			return user;
		};
	}

	@Bean
	public JsonFileItemWriter<UserItemVO> jsonItemWriter() {
		return new JsonFileItemWriterBuilder<UserItemVO>().jsonObjectMarshaller(new JacksonJsonObjectMarshaller<>())
				.resource(new FileSystemResource("D:/output.json")).name("jsonItemWriter").build();
	}
}
