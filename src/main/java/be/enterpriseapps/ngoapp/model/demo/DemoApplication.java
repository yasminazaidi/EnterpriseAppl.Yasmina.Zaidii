package be.enterpriseapps.ngoapp.model.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = {"be.enterpriseapps.ngoapp.model.demo", "repository" })
@EntityScan(basePackages = {"be.enterpriseapps.ngoapp.model.demo.model", "model"} )
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

}
