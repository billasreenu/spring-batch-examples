package com.billa.batch.json.runner;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class SpringBatchJobRunner implements CommandLineRunner {

	@Autowired
	JobLauncher jobLauncher;

	@Autowired
	Job sampleJob;

	@Override
	public void run(String... args) throws Exception {

		JobParameters params = new JobParametersBuilder().addLong("time", System.currentTimeMillis()).toJobParameters();

		JobExecution jobExecution = jobLauncher.run(sampleJob, params);

		System.out.println("Job Status: " + jobExecution.getStatus());
	}

}
