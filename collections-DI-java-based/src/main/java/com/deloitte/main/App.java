package com.deloitte.main;


import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.deloitte.beans.Question;
import com.deloitte.config.AppConfig;

public class App 
{
    public static void main( String[] args )
    {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        Question question=context.getBean(Question.class);
        question.display();
    }
}
