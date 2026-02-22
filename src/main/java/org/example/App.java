package org.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App
{
    public static void main( String[] args )
    {
    //        ClassPathXmlApplicationContext is a container which will load the beans defined in the XML file
    //        ApplicationContext context  is an interface which is implemented by ClassPathXmlApplicationContext.
    //        Beans are the objects that are managed by the Spring(Framework) IoC container.
            ApplicationContext context  = new ClassPathXmlApplicationContext("spring.xml");
    //        Retrieving the bean from the container
            Alien obj = (Alien) context.getBean("alien");
            obj.age = 22;
            obj.code();
            System.out.println("Alien age: " + obj.age);

            Alien obj2 = (Alien) context.getBean("alien");
            obj2.code();
            System.out.println("Alien age: " + obj2.age);

    }
}
