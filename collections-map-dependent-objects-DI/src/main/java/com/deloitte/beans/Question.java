package com.deloitte.beans;

import java.util.Map;

public class Question {

	private int id;
	private String name;
	private Map<User, Answer> details;

	public void setId(int id) {
		this.id = id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setDetails(Map<User, Answer> details) {
		this.details = details;
	}

	public void display() {
		System.out.println("Question id is:" + id);
		System.out.println("Question is:" + name);

		System.out.println("Responses from Map is:");
		details.forEach((user, answer) -> System.out.println("user+ :::" + answer));

	}

}
