package iuh.fit.se.lab06.bai2.javaconfig;

import iuh.fit.se.lab06.bai2.model.Employee;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainJavaConfig {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(JavaConfig.class);
        Employee emp = context.getBean(Employee.class);
        System.out.println("Java-Based Config: " + emp);
    }
}
