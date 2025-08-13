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

	public Question(int id, String name, List<String> answers, Set<String> users, Map<String, String> responses) {
		super();
		this.id = id;
		this.name = name;
		this.answers = answers;
		this.users = users;
		this.responses = responses;
	}

	public void display() {
		System.out.println("Question id is:" + id);
		System.out.println("Question is:" + name);
		System.out.println("Responses are:");

		answers.forEach(answer -> System.out.println(answer));

		System.out.println("Responded people are:");
		users.forEach(user -> System.out.println(user));

		System.out.println("Responses from Map is:");
		responses.forEach((name, answer) -> System.out.println("name+ :::" + answer));

	}

}
