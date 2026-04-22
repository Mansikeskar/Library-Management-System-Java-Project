package com.linkcode.Library;

public class Books {
	
	private String id;
	private String name;
	private String AuthorName;
	private double Price;
	private boolean Available=true;
	public Books(String id, String name, String authorName, double price, boolean available) {
		super();
		this.id = id;
		this.name = name;
		AuthorName = authorName;
		Price = price;
		Available = available;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAuthorName() {
		return AuthorName;
	}
	public void setAuthorName(String authorName) {
		AuthorName = authorName;
	}
	public double getPrice() {
		return Price;
	}
	public void setPrice(double price) {
		Price = price;
	}
	public boolean isAvailable() {
		return Available;
	}
	public void setAvailable(boolean available) {
		Available = available;
	}
	
	
	
	

}
