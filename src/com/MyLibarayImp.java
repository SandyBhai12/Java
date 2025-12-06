package com;

import java.util.ArrayList;

class Book{
	String bookName,author;
	
	public Book(String bookName,String author) {
		this.author=author;
		this.bookName=bookName;
		
	}

	@Override
	public String toString() {
		return "Book [book=" + bookName + ", author=" + author + "]";
	}
	
	
}

class MyLibaray{
	public ArrayList<Book> books;
//	public String issueTo;
	public MyLibaray(ArrayList<Book> books) {
		this.books=books;
	}
	
	public void addBook(Book book) {
		System.out.println("The book is added to libaray ");
		this.books.add(book);
	}
	
	public void removeBook(Book book) {
		System.out.println("the book is removed from the library");
		books.remove(book);
	}
	
	public void returnBook(Book book) {
		System.out.println("The book is return to the libaray.");
		this.books.add(book);
	}
	
	public void issueBook(Book book,String issueTo) {
		System.out.println("the book is issued to "+issueTo+book);
		this.books.remove(book);
		
	}
	  @Override
	    public String toString() {
	        return "MyLibrary Books: " + books;
	    }
	
}


public class MyLibarayImp {
	public static void main(String[] args) {
		
		ArrayList<Book> arrBooks=new ArrayList<Book>();
		arrBooks.add(new Book("Marvel", "Tony"));
		Book b=new Book("Dell", "elon musk");
		arrBooks.add(b);
		Book b1=new Book("Dell1", "musk");
		arrBooks.add(b1);
		Book b2=new Book("science", "sandy");
		arrBooks.add(b2);
		MyLibaray m1=new MyLibaray(arrBooks);
		System.out.println(m1);
		m1.issueBook(b, "sandeep");
		m1.removeBook(b);
		System.out.println(m1);
		
	}

	
}
