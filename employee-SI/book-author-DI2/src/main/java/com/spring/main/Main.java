package com.spring.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import com.spring.beans.Book;

public class Main
{
    public static void main(String[] args) {
    	ApplicationContext context=new ClassPathXmlApplicationContext("beans.xml");
    	Book book=context.getBean(Book.class);
    	System.out.println(book);
    
  
    }
}
