package iuh.fit.se.lab06.example4;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {

        ApplicationContext context = new ClassPathXmlApplicationContext("beans4.xml");

        Person person = context.getBean("person", Person.class);

        System.out.println(person);
    }
}
