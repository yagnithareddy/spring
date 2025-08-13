package com.deloitte.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.deloitte.beans.Team;

public class App
{
    public static void main(String[] args)
    {
    	ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
        Team team = context.getBean(Team.class);
        team.print();
    }
}
