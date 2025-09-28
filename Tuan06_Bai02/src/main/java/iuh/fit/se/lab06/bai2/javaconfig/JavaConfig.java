package iuh.fit.se.lab06.bai2.javaconfig;

import iuh.fit.se.lab06.bai2.model.Address;
import iuh.fit.se.lab06.bai2.model.Employee;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JavaConfig {
    @Bean
    public Address address() {
        return new Address("Can Tho", "Ninh Kieu", "Vietnam");
    }

    @Bean
    public Employee employee() {
        return new Employee(301, "Pham Van D", address());
    }
}
