package iuh.fit.se.lab06.example2;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("beans2.xml");
        Student student = context.getBean("student2", Student.class);
        System.out.println(student);
    }
}
