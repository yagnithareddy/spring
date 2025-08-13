package com.deloitte.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.deloitte.beans.HelloWorld;

/**
 * Hello world!
 *
 */
public class App
{
    public static void main( String[] args )
    {
        ApplicationContext context = new ClassPathXmlApplicationContext("sp-config.xml");
        HelloWorld helloWorld = (HelloWorld) context.getBean("hello");
        System.out.println(helloWorld.getMessage());
    }
}
