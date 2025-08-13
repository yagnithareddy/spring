package com.deloitte.main;


import org.springframework.context.annotation.AnnotationConfigApplicationContext;


import com.deloitte.beans.Team;
import com.deloitte.config.AppConfig;

public class App
{
    public static void main(String[] args)
    {
    	AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        Team team = context.getBean(Team.class);
        team.print();
    }
}
