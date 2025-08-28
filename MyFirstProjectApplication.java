package com.firstProject.myFirstProject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.mongo.MongoAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.mongodb.MongoDatabaseFactory;
import org.springframework.data.mongodb.MongoTransactionManager;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication

//@spring boot application = @configuration + @enableautoconfiguration + @componentscan

// @configuration: - marks the class as the source of bean definitions for the application context.

// @enable auto-configuration: - tells spring boot to automatically configure the application based on the dependencies
// present in the class path. reduces the time for manual config and setup. makes the application easier to create production
// ready applications.

//component scan: - tells spring to scan the package for components, configurations and services.
// this allows spring to discover and register beans


@EnableTransactionManagement

@EnableMongoRepositories(basePackages = "com.firstProject.myFirstProject.repository")

public class MyFirstProjectApplication {
	public static void main(String[] args)
	{
		SpringApplication.run(MyFirstProjectApplication.class, args);
	}

	@Bean
	public PlatformTransactionManager add(MongoDatabaseFactory dbFactory)
	{
		return new MongoTransactionManager(dbFactory);
	}
}


// spring boot :- provides auto-configuration, embedded servers and production ready interfaces

