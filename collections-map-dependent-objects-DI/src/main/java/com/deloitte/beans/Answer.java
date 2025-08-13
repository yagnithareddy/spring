package com.deloitte.beans;

public class Answer {
	
	private int answerId;
	private String answer;
	
	
	public void setAnswerId(int answerId) {
		this.answerId = answerId;
	}
	public void setAnswer(String answer) {
		this.answer = answer;
	}
	
	
	@Override
	public String toString() {
		return "Answer [answerId=" + answerId + ", answer=" + answer + "]";
	}
	
	

}
