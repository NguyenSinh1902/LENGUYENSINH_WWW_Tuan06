package iuh.fit.se.lab06.bai2.annotation;

import iuh.fit.se.lab06.bai2.model.Employee;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "iuh.fit.se.lab06.bai2.model")
public class MainAnnotation {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(MainAnnotation.class);
        Employee emp = context.getBean(Employee.class);
        System.out.println("Annotation-Based: " + emp);
    }
}
