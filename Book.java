package com;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Book {
	    int id;
	    String title;
	    String author;
	    boolean isBorrowed;

	    Book(int id, String title, String author) {
	        this.id = id;
	        this.title = title;
	        this.author = author;
	        this.isBorrowed = false;
	    }
	}

 class LibraryManagementSystem {
	    static Scanner sc = new Scanner(System.in);
	    static List<Book> books = new ArrayList<>();
	    static int bookIdCounter = 1;

	    public static void main(String[] args) {
	        int choice;
	        do {
	            System.out.println("\n--- Digital Library Management ---");
	            System.out.println("1. Admin Login");
	            System.out.println("2. User Access");
	            System.out.println("3. Exit");
	            System.out.print("Enter your choice: ");
	            choice = sc.nextInt();

	            switch (choice) {
	                case 1:
	                    adminMenu();
	                    break;
	                case 2:
	                    userMenu();
	                    break;
	                case 3:
	                    System.out.println("Exiting... Thank you!");
	                    break;
	                default:
	                    System.out.println("Invalid choice.");
	            }
	        } while (choice != 3);
	    }

	    static void adminMenu() {
	        System.out.print("Enter Admin Password: ");
	        String pwd = sc.next();
	        if (!pwd.equals("admin123")) {
	            System.out.println("Access Denied.");
	            return;
	        }

	        int option;
	        do {
	            System.out.println("\n--- Admin Menu ---");
	            System.out.println("1. Add Book");
	            System.out.println("2. View Books");
	            System.out.println("3. Delete Book");
	            System.out.println("4. Back to Main Menu");
	            System.out.print("Enter option: ");
	            option = sc.nextInt();

	            switch (option) {
	                case 1:
	                    addBook();
	                    break;
	                case 2:
	                    viewBooks();
	                    break;
	                case 3:
	                    deleteBook();
	                    break;
	                case 4:
	                    System.out.println("Returning to main menu...");
	                    break;
	                default:
	                    System.out.println("Invalid option.");
	            }
	        } while (option != 4);
	    }

	    static void userMenu() {
	        int option;
	        do {
	            System.out.println("\n--- User Menu ---");
	            System.out.println("1. View Books");
	            System.out.println("2. Search Book");
	            System.out.println("3. Borrow Book");
	            System.out.println("4. Back to Main Menu");
	            System.out.print("Enter option: ");
	            option = sc.nextInt();

	            switch (option) {
	                case 1:
	                    viewBooks();
	                    break;
	                case 2:
	                    searchBook();
	                    break;
	                case 3:
	                    borrowBook();
	                    break;
	                case 4:
	                    System.out.println("Returning to main menu...");
	                    break;
	                default:
	                    System.out.println("Invalid option.");
	            }
	        } while (option != 4);
	    }

	    static void addBook() {
	        System.out.print("Enter Book Title: ");
	        sc.nextLine();
	        String title = sc.nextLine();
	        System.out.print("Enter Author Name: ");
	        String author = sc.nextLine();

	        Book book = new Book(bookIdCounter++, title, author);
	        books.add(book);
	        System.out.println("Book added successfully!");
	    }

	    static void viewBooks() {
	        if (books.isEmpty()) {
	            System.out.println("No books available.");
	            return;
	        }

	        System.out.println("\nAvailable Books:");
	        for (Book book : books) {
	            String status = book.isBorrowed ? "Borrowed" : "Available";
	            System.out.println("ID: " + book.id + ", Title: " + book.title + ", Author: " + book.author + ", Status: " + status);
	        }
	    }

	    static void deleteBook() {
	        System.out.print("Enter Book ID to delete: ");
	        int id = sc.nextInt();

	        boolean removed = books.removeIf(book -> book.id == id);
	        if (removed) {
	            System.out.println("Book deleted.");
	        } else {
	            System.out.println("Book not found.");
	        }
	    }

	    static void searchBook() {
	        System.out.print("Enter keyword to search (title/author): ");
	        sc.nextLine();
	        String keyword = sc.nextLine().toLowerCase();

	        boolean found = false;
	        for (Book book : books) {
	            if (book.title.toLowerCase().contains(keyword) || book.author.toLowerCase().contains(keyword)) {
	                String status = book.isBorrowed ? "Borrowed" : "Available";
	                System.out.println("ID: " + book.id + ", Title: " + book.title + ", Author: " + book.author + ", Status: " + status);
	                found = true;
	            }
	        }

	        if (!found) {
	            System.out.println("No matching books found.");
	        }
	    }

	    static void borrowBook() {
	        System.out.print("Enter Book ID to borrow: ");
	        int id = sc.nextInt();

	        for (Book book : books) {
	            if (book.id == id) {
	                if (!book.isBorrowed) {
	                    book.isBorrowed = true;
	                    System.out.println("Book borrowed successfully.");
	                    return;
	                } else {
	                    System.out.println("Book is already borrowed.");
	                    return;
	                }
	            }
	        }
	        System.out.println("Book not found.");
	    }
 }
