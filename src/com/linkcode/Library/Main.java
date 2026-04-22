package com.linkcode.Library;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
	
	static BookInventory book = new BookInventory();
	static Scanner sc = new Scanner(System.in);
	static boolean flag = true;
	
	public static void main(String[] args) {
		
		initializeBook();
		
		while(flag) {
			System.out.println("-----------LIBRARY MANAGEMENT SYSTEM-------------");
			System.out.println("1.Admin");
			System.out.println("2.Student");
			System.out.println("3.Teacher");
			System.out.println("4.Exit");
			
			int ch;
			try {
				ch = sc.nextInt();
			} catch (Exception e) {
				System.out.println("Enter number only!");
				sc.next();
				continue;
			}
			
			switch(ch) {
			case 1 -> showAdminMenu();
			case 2 -> showStudentMenu();
			case 3 -> showTeacherMenu();
			case 4 -> flag = false;
			default -> System.out.println("Invalid choice");
			}
		}
	}

	// ================= ADMIN =================
	private static void showAdminMenu() {
		System.out.println("Enter Username");
		String user = sc.next();
		System.out.println("Enter Password");
		String pass = sc.next();
		
		Admin a = new Admin();
		
		if(a.login(user, pass)) {
			
			boolean adminflag = true;
			
			while(adminflag) {
				System.out.println("--------------------Admin Menu-------------------");
				System.out.println("1.Add Books");
				System.out.println("2.Remove Books");
				System.out.println("3.Update Price");
				System.out.println("4.Update Availability");
				System.out.println("5.Show Books");
				System.out.println("6.Go Back");
				
				int ch1 = sc.nextInt();
				
				switch(ch1) {
				
				case 1 -> {
					System.out.println("1.Motivational 2.Story 3.Spiritual 4.Course 5.Vision");
					int type = sc.nextInt();
					sc.nextLine();
					
					System.out.println("Enter Id:");
					String id = sc.nextLine();
					
					System.out.println("Enter Name:");
					String name = sc.nextLine();
					
					System.out.println("Enter Author:");
					String author = sc.nextLine();
					
					System.out.println("Enter Price:");
					double price = sc.nextDouble();
					
					switch(type) {
					case 1 -> book.addBook(new MotivationalBook(id,name,author,price,true));
					case 2 -> book.addBook(new StoryBase(id,name,author,price,true));
					case 3 -> book.addBook(new Spiritual(id,name,author,price,true));
					case 4 -> book.addBook(new CourseBase(id,name,author,price,true));
					case 5 -> book.addBook(new VisionBase(id,name,author,price,true));
					}
					
					System.out.println("Book Added!");
				}
				
				case 2 -> {
					System.out.println("Enter Id:");
					book.removeBook(sc.next());
				}
				
				case 3 -> {
					System.out.println("Enter Id:");
					String id = sc.next();
					System.out.println("Enter Price:");
					double price = sc.nextDouble();
					book.updateBookPrice(id, price);
				}
				
				case 4 -> {
					System.out.println("Enter Id:");
					String id = sc.next();
					System.out.println("Available (true/false):");
					boolean status = sc.nextBoolean();
					book.updateAvailability(id, status);
				}
				
				case 5 -> {
					for(Books b : book.getAllBooks()) {
						System.out.println(b.getId()+" | "+b.getName()+" | "+b.getAuthorName()+" | "+b.getPrice()+" | "+(b.isAvailable()?"Yes":"No"));
					}
				}
				
				case 6 -> adminflag = false;
			}
			}
		}
	}

	// ================= STUDENT =================
	private static void showStudentMenu() {

		sc.nextLine();

		System.out.println("Enter Your Name:");
		String name = sc.nextLine();

		System.out.println("Enter Your Email:");
		String email = sc.nextLine();

		boolean f = true;

		while(f) {
			System.out.println("1.View Books");
			System.out.println("2.Issue Book");
			System.out.println("3.Return Book");
			System.out.println("4.Exit");

			int ch = sc.nextInt();

			switch(ch) {

			case 1 -> {
				for(Books b : book.getAllBooks()) {
					System.out.println(b.getId()+" | "+b.getName()+" | "+(b.isAvailable()?"Yes":"No"));
				}
			}

			case 2 -> {
				System.out.println("Enter Book ID:");
				String id = sc.next();

				Books b = FindBookById(id);

				if(b != null && b.isAvailable()) {

					System.out.println("Enter number of days:");
					int days = sc.nextInt();

					double total = b.getPrice() * days;

					b.setAvailable(false);

					System.out.println("Book Issued Successfully!");
					System.out.println("Total Bill: " + total);

					EmailService.sendBookConfirmation(email, b, days);

				} else {
					System.out.println("Book Not Available!");
				}
			}

			case 3 -> {
				System.out.println("Enter Book ID:");
				String id = sc.next();

				Books b = FindBookById(id);

				if(b != null && !b.isAvailable()) {
					b.setAvailable(true);
					System.out.println("Book Returned Successfully!");
				}
			}

			case 4 -> f = false;
			}
		}
	}

	// ================= TEACHER =================
	private static void showTeacherMenu() {

		sc.nextLine();

		System.out.println("Enter Teacher Name:");
		String name = sc.nextLine();

		System.out.println("Enter Teacher Email:");
		String email = sc.nextLine();

		boolean f = true;

		while(f) {
			System.out.println("1.View Books");
			System.out.println("2.Issue Book");
			System.out.println("3.Return Book");
			System.out.println("4.Exit");

			int ch = sc.nextInt();

			switch(ch) {

			case 1 -> {
				for(Books b : book.getAllBooks()) {
					System.out.println(b.getId()+" | "+b.getName()+" | "+(b.isAvailable()?"Yes":"No"));
				}
			}

			case 2 -> {
				System.out.println("Enter Book ID:");
				String id = sc.next();

				Books b = FindBookById(id);

				if(b != null && b.isAvailable()) {

					System.out.println("Enter number of days:");
					int days = sc.nextInt();

					double total = b.getPrice() * days;

					b.setAvailable(false);

					System.out.println("Book Issued Successfully!");
					System.out.println("Total Bill: " + total);

					EmailService.sendBookConfirmation(email, b, days);

				}
			}

			case 3 -> {
				System.out.println("Enter Book ID:");
				String id = sc.next();

				Books b = FindBookById(id);

				if(b != null && !b.isAvailable()) {
					b.setAvailable(true);
					System.out.println("Book Returned Successfully!");
				}
			}

			case 4 -> f = false;
			}
		}
	}

	// ================= COMMON =================
	public static Books FindBookById(String id) {
		for(Books b : book.getAllBooks()) {
			if(b.getId().equals(id)) return b;
		}
		return null;
	}

	private static void initializeBook() {
		book.addBook(new MotivationalBook("m1","Motivational1","Author1", 200, true));
		book.addBook(new MotivationalBook("m2","Motivational2","Author2", 250, true));
	}
}