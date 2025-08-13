package com.deloitte.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.deloitte.beans.HelloWorld;

/**
 * Hello world!
 *
 */
public class App
{
    public static void main(String[] args)
    {
    	AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext();
    	context.scan("com");
    	context.refresh();
        HelloWorld helloWorld = context.getBean(HelloWorld.class);
        System.out.println(helloWorld.getMessage());
        context.close();
    }
}
