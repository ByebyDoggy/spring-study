package org.byebydoggy;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.byebydoggy.pojo.Person;

public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
        Person person = context.getBean("examplePerson", Person.class);
        System.out.println(person);
        System.out.println(person.getName());
    }
}
