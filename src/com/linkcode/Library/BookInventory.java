package com.linkcode.Library;

import java.util.ArrayList;

public class BookInventory {
	
	ArrayList<Books> books;
	static BookInventory book = new BookInventory();
	
	public BookInventory() {
		this.books = new ArrayList<Books>();
	}
	
	public void addBook(Books book) {
		books.add(book);
	}
	
	public void removeBook(Books book) {
		books.remove(book);
	}
	
	// ✅ remove by id (already added fix)
	public void removeBook(String id) {
		Books removeBook = null;
		
		for(Books b : books) {
			if(b.getId().equals(id)) {
				removeBook = b;
				break;
			}
		}
		
		if(removeBook != null) {
			books.remove(removeBook);
			System.out.println("Book Removed Successfully!");
		} else {
			System.out.println("Book Not Found!");
		}
	}
	
	// ✅ NEW METHOD 1
	public void updateBookPrice(String id, double newPrice) {

		boolean found = false;

		for (Books b : books) {
			if (b.getId().equals(id)) {
				b.setPrice(newPrice);
				System.out.println("Book Price Updated Successfully!");
				found = true;
				break;
			}
		}

		if (!found) {
			System.out.println("Book Not Found!");
		}
	}
	
	// ✅ NEW METHOD 2
	public void updateAvailability(String id, boolean status) {

		boolean found = false;

		for (Books b : books) {
			if (b.getId().equals(id)) {
				b.setAvailable(status);
				System.out.println("Book Availability Updated!");
				found = true;
				break;
			}
		}

		if (!found) {
			System.out.println("Book Not Found!");
		}
	}
	
	public ArrayList<Books> getAllBooks() {
		return books;
	}
	
	public void showAllBooks(Class<?> type) {
		System.out.println();
		System.out.println("-------------------------------------------------------"+type.getSimpleName()+" List---------------------------------------------------------");
		System.out.println();
		System.out.println("----------------------------------------------------------------------------------------------------------------------------------------------");
		System.out.println("-----------------------------------------------------------------------------------------------------------------------------------------------");
		System.out.println(" |       BookId        |          BookName         |         BookAuthor         |          BookPrice          |          Status           |");
		System.out.println("-----------------------------------------------------------------------------------------------------------------------------------------------");
		
		for(Books book : books) {
			if(type.isInstance(book) && book.isAvailable()) {
				System.out.println("|\t"+book.getId()+"\t\t|\t"+book.getName()+"\t\t|\t"+book.getAuthorName()+"\t|\t"+book.getPrice()+"\t|\t"+(book.isAvailable()?"Yes":"No")+"\t|\t");		
			}
		}
	}
}