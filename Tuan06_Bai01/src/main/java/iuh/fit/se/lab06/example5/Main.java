package iuh.fit.se.lab06.example5;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {

        ApplicationContext ctx = new ClassPathXmlApplicationContext("beans5.xml");

        Class_ clazz = ctx.getBean("class2", Class_.class);
        System.out.println(clazz);
    }
}
