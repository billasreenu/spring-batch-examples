package com.billa.batch.xml.jobs;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.xml.StaxEventItemReader;
import org.springframework.batch.item.xml.StaxEventItemWriter;
import org.springframework.batch.item.xml.builder.StaxEventItemReaderBuilder;
import org.springframework.batch.item.xml.builder.StaxEventItemWriterBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.WritableResource;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import org.springframework.transaction.PlatformTransactionManager;

import com.billa.batch.xml.vo.EmployeeItemVO;

@Configuration
public class SpringBatchJobConfig {

	@Bean
	Job job(Step xmlStep, JobRepository jobRepository) {

		var builder = new JobBuilder("xml-job", jobRepository);
		return builder.start(xmlStep).build();
	}

	@Bean
	public Step xmlstep(StaxEventItemReader<EmployeeItemVO> reader, StaxEventItemWriter<EmployeeItemVO> writer,
			JobRepository jobRepository, PlatformTransactionManager transactionManager) {

		var builder = new StepBuilder("xml-step", jobRepository);
		return builder.<EmployeeItemVO, EmployeeItemVO>chunk(1, transactionManager).reader(reader)
				.processor(itemProcessor()).writer(writer).build();
	}

	@Bean
	@StepScope
	public StaxEventItemReader<EmployeeItemVO> itemReader() {
		Jaxb2Marshaller jaxb2Marshaller = new Jaxb2Marshaller();
		jaxb2Marshaller.setClassesToBeBound(EmployeeItemVO.class);

		return new StaxEventItemReaderBuilder<EmployeeItemVO>().name("employeeXmlFileReader")
				.resource(new ClassPathResource("input-data.xml")).addFragmentRootElements("employee")
				.unmarshaller(jaxb2Marshaller).build();
	}

	@Bean
	public ItemProcessor<EmployeeItemVO, EmployeeItemVO> itemProcessor() {
		return user -> {
			// Process user if needed
			System.out.println("employee id " + user.getId() + " , name " + user.getFirstName());
			return user;
		};
	}

	@Bean
	public StaxEventItemWriter<EmployeeItemVO> itemWriter() {
		Jaxb2Marshaller jaxb2Marshaller = new Jaxb2Marshaller();
		jaxb2Marshaller.setClassesToBeBound(EmployeeItemVO.class);

		WritableResource outputXml = new FileSystemResource("D:/xml-output.xml");

		return new StaxEventItemWriterBuilder<EmployeeItemVO>().name("employeeXmlFileWriter")
				.marshaller(jaxb2Marshaller).resource(outputXml).rootTagName("employees").overwriteOutput(true).build();
	}
}
