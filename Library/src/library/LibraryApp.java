package library;

import java.util.Scanner;

public class LibraryApp {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		Library library = new Library();
		int choice;
		do {
			System.out.println("<-<-<-<-Library Menu->->->->");
			System.out.println("1. Add Book");
			System.out.println("2. Borrow Book");
			System.out.println("3. Return Book");
			System.out.println("4. Show all Book");
			System.out.println("5.Exit");
			System.out.println("Enter your choice");
			choice = sc.nextInt();
			sc.nextLine();

			switch (choice) {
			case 1:
				System.out.println("Enter Book Id ");
				int id = sc.nextInt();
				sc.nextLine();

				System.out.println("Enter book title :");
				String title = sc.nextLine();
				System.out.println("Enter Book Author :");
				String author = sc.nextLine();

				Book newBook = new Book(id, title, author);
				library.addBook(newBook);
				break;
			case 2:
				System.out.println("Enter Book ID to Borrow");
				int borrowId = sc.nextInt();
				sc.nextLine();
				library.borrowBook(borrowId);
				break;
			case 3:
				System.out.println("Enter book Id to Return");
				int returnId = sc.nextInt();
				library.returnBook(returnId);
				break;
			case 4:
				library.showAllBooks();
				break;
			case 5:
				System.out.println("Exiting...");
				break;
			default:
				System.out.println("Invalid choice ");

			}

		} while (choice != 5);
		sc.close();
	}

}
