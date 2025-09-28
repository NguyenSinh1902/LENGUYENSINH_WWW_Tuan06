package iuh.fit.se.lab06.example3;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("beans3.xml");
        Student student = context.getBean("student3", Student.class);
        System.out.println(student);
    }
}
