package co.edu.ue;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan(basePackages = {"co.edu.ue.entities"})
@EnableJpaRepositories(basePackages = {"co.edu.ue.jpa"})
@ComponentScan(basePackages= {"co.edu.ue.controller", "co.edu.ue.service",
		"co.edu.ue.repository", "co.edu.ue.interfaces", "co.edu.ue.jpa", "co.edu.ue"})
public class TiempoConPropositoApplication {

	public static void main(String[] args) {
		SpringApplication.run(TiempoConPropositoApplication.class, args);
	}

}
