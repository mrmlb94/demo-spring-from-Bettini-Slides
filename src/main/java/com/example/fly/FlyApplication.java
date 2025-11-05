package com.example.fly;

import com.example.fly.model.Person;
import com.example.fly.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Component;

@SpringBootApplication
public class FlyApplication {

	public static void main(String[] args) {
		SpringApplication.run(FlyApplication.class, args);
	}
	@Component
	static class RepositoryInitializer implements CommandLineRunner {
		@Autowired
		private PersonRepository personRepository;
		@Override
		public void run(String... args) throws Exception {
			personRepository.save(new Person("Mario", "Rossi"));
			personRepository.save(new Person("Carlo", "Rossi"));
			personRepository.save(new Person("Paolo", "Bianchi"));
		}
	}
}
