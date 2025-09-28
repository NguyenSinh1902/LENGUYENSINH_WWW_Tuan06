package iuh.fit.se.lab06.bai2.xmlconfig;

import iuh.fit.se.lab06.bai2.model.Employee;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainXML {
    public static void main(String[] args) {
        ApplicationContext context1 = new ClassPathXmlApplicationContext("beans-employee-setter.xml");
        Employee e1 = context1.getBean("employee1", Employee.class);
        System.out.println("Setter Injection: " + e1);

        ApplicationContext context2 = new ClassPathXmlApplicationContext("beans-employee-constructor.xml");
        Employee e2 = context2.getBean("employee2", Employee.class);
        System.out.println("Constructor Injection: " + e2);
    }
}
