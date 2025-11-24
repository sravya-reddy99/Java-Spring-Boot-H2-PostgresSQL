package com.firstproject.demo;

import java.time.LocalDateTime;

import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

import com.firstproject.demo.run.Location;
import com.firstproject.demo.run.Run;
import com.firstproject.demo.user.User;
import com.firstproject.demo.user.UserHttpClient;
import com.firstproject.demo.user.UserRestClient;
import com.firstproject.demo.run.JdbcClientRunRepository;

@SpringBootApplication
public class Application {
	
	private static final org.slf4j.Logger logger = org.slf4j.LoggerFactory.getLogger(Application.class);


	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(Application.class, args);
		Welcome wc = (Welcome) context .getBean("welcome");
		System.out.println(wc);
		
		logger.info("Application started success");	
		
	}

	@Bean
	UserHttpClient userHttpClient() {
		RestClient restClient = RestClient.create("https://jsonplaceholder.typicode.com");
		HttpServiceProxyFactory factory = HttpServiceProxyFactory.builderFor(RestClientAdapter.create(restClient)).build();
		return factory.createClient(UserHttpClient.class);
	}

	// @Bean
	// CommandLineRunner runner(RunRepository runRepository) {
	// 	return args -> {
	// 		logger.info("Executing CommandLineRunner");
	// 		Run run = new Run(1, "Morning Run", LocalDateTime.now(), LocalDateTime.now().plusHours(1), 5, Location.OUTDOOR);
	// 		runRepository.create(run);
	// 		logger.info("Run Details: {}", run);
	// 	};
	// }

	// @Bean
	// CommandLineRunner runner(UserRestClient userRestClient) {
	// 	return args -> {
	// 		logger.info("Executing UserRestClient CommandLineRunner");
	// 		List<User> users = userRestClient.getUsers();
	// 		System.out.println(users);
	// 		System.out.println("Sravya");
	// 		User user = userRestClient.getUserById(1);
	// 		System.out.println(user);
	// 	};
	// }	

	@Bean
	CommandLineRunner runner(UserHttpClient userHttpClient) {
		return args -> {
			logger.info("Executing UserHttpClient CommandLineRunner");
			List<User> users = userHttpClient.findAll();
			System.out.println(users);
			User user = userHttpClient.findById(1);
			System.out.println(user);
		};
	}

}
