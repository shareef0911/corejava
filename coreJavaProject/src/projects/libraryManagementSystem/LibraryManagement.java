package projects.libraryManagementSystem;

import java.util.Scanner;

public class LibraryManagement {

	public static void main(String[] args) {

		Library l = new Library();

		Scanner sc = new Scanner(System.in);

		while (true) {
			System.out.println("===============================");
			System.out.println("1.Add a Book");
			System.out.println("2.Update a Book");
			System.out.println("3.Remove Book ");
			System.out.println("4.Display all Books");
			System.out.println("5.Exit");

			System.out.println("Enter your Choice");
			int choice = sc.nextInt();

			switch (choice) {
			case 1 -> {
				System.out.println("Enter a BoodID : ");
				int bookId = sc.nextInt();
				System.out.println("Enter Book title : ");
				sc.nextLine();
				String bookTitle = sc.nextLine();
				System.out.println("Enter Book Author Name : ");
				String bookAuthor = sc.nextLine();
				Book books = new Book(bookId, bookTitle, bookAuthor);
				l.addBook(bookId, books);
			}
			case 2 -> {
				System.out.println("Enter a BoodID : ");
				int bookId = sc.nextInt();
				System.out.println("Enter Book title : ");
				sc.nextLine();
				String bookTitle = sc.nextLine();
				System.out.println("Enter Book Author Name : ");
				String bookAuthor = sc.nextLine();
				Book books = new Book(bookId, bookTitle, bookAuthor);
				l.updateBook(bookId, books);
			}
			case 3 -> {
				System.out.println("Enter a BoodID : ");
				int bookId = sc.nextInt();
				l.deleteBook(bookId);
			}
			case 4 -> {
				l.displayAll();
			}
			case 5 -> {
				sc.close();
				System.exit(0);
			}
			default -> {
				System.out.println("Invalid Choice !!");
			}
		}
	}
		
			
		
	}

}
