package com.deloitte.beans;

import java.util.List;
import java.util.Set;
import java.util.Map;

public class Question {
	
	private int id;
	private String name;
	private List<String> answers;
	private Set<String> users;
	private Map<String, String> responses;
	private Map<String, String> properties;
	
	
	
	public void setId(int id) {
		this.id = id;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setAnswers(List<String> answers) {
		this.answers = answers;
	}
	public void setUsers(Set<String> users) {
		this.users = users;
	}
	public void setResponses(Map<String, String> responses)
	{
		this.responses=responses;
	}
	public void setProperties(Map<String, String> properties)
	{
		this.properties=properties;
	}
	public void display() {
		System.out.println("Question id is:"+id);
		System.out.println("Question is:"+name);
		System.out.println("Responses are:");
		
		answers.forEach(answer -> System.out.println(answer));
		
		System.out.println("Responded people are:");
		users.forEach(user -> System.out.println(user));
		
		System.out.println("Responses from Map is:");
		responses.forEach((name, answer) -> System.out.println("name+ :::" + answer));
		
		System.out.println("Responses form properties are:");
		properties.forEach((name, response) -> System.out.println("name+ :::" + response));
	}

}
