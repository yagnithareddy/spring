package com.deloitte.config;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.deloitte.beans.Question;


@Configuration
public class AppConfig {
	
	@Bean
	public Question getQuestion() {
		
		List<String> answerList=Arrays.asList("java is robust", "java is secure");
		Question question = new Question(1, "what is java?", answerList, getUsers(), getMap());
		return question;
	}
	
	public Set<String> getUsers() {
		Set<String> set = new TreeSet<>();
		set.add("yagnitha");
		set.add("nishanth");
		return set;
	}
	
	public Map<String, String> getMap() {
		Map<String, String> map = new TreeMap<>();
		map.put("divya", "java is PI");
		map.put("anitha", "java is robust");
		map.put("jaya", "java is scalable");
		map.put("surekha", "java is multithreaded");
		return map;
	}
	

}
