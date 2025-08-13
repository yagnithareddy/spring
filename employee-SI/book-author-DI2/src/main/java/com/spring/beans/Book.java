package com.spring.beans;

public class Book {
	
	private int bookId;
	private String bookName;
	private double cost;
	private Author author;
	public Book(int bookId, String bookName, double cost, Author author) {
		super();
		this.bookId = bookId;
		this.bookName = bookName;
		this.cost = cost;
		this.author = author;
	}
	@Override
	public String toString() {
		return "Book [bookId=" + bookId + ", bookName=" + bookName + ", cost=" + cost + ", author=" + author + "]";
	}
	
	

}
