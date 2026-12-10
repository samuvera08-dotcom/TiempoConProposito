package co.ue.edu;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;


@SpringBootApplication
@EntityScan(basePackages = {"co.ue.edu.entities"})
@EnableJpaRepositories(basePackages = {"co.ue.edu.jpa"})
@ComponentScan(basePackages= {"co.ue.edu.controller", "co.ue.edu.service",
		"co.ue.edu.repository", "co.ue.edu.interfaces", "co.ue.edu.jpa", "co.ue.edu"})
public class TiempoConPropositoApplication {

	public static void main(String[] args) {
		SpringApplication.run(TiempoConPropositoApplication.class, args);
	}

}
