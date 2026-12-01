package co.ue.edu;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@org.springframework.context.annotation.ComponentScan(
    basePackages = {"co.ue.edu", "co.edu.ue"})
@org.springframework.boot.persistence.autoconfigure.EntityScan(
    basePackages = {"co.ue.edu", "co.edu.ue.entities"})
@org.springframework.data.jpa.repository.config.EnableJpaRepositories(
    basePackages = {"co.ue.edu", "co.edu.ue.jpa"})
public class TiempoConPropositoApplication {

    public static void main(String[] args) {
        SpringApplication.run(TiempoConPropositoApplication.class, args);
    }
}
