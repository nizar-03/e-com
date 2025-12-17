package org.nizar.customerservice;

import org.nizar.customerservice.config.CustomerConfigParams;
import org.nizar.customerservice.entities.Customer;
import org.nizar.customerservice.repository.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableConfigurationProperties(CustomerConfigParams.class)
public class CustomerServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CustomerServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(CustomerRepository customerRepository){
        return args -> {
            customerRepository.save(Customer.builder()
                            .name("nizar")
                            .email("nizar@gmail.com")
                    .build());

            customerRepository.save(Customer.builder()
                            .name("nizar2")
                            .email("nizar2@gmail.com")
                    .build());

            customerRepository.save(Customer.builder()
                            .name("nizar3")
                            .email("nizar3@gmail.com")
                    .build());

            customerRepository.findAll().forEach(c->{
                System.out.println("===========================");
                System.out.println(c.getId());
                System.out.println(c.getName());
                System.out.println(c.getEmail());
                System.out.println("===========================");
            });
        };
    }

}
