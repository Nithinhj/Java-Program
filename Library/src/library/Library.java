package library;

import java.util.ArrayList;


public class Library {
	private ArrayList<Book> books;

	public Library() {
		books = new ArrayList<>();

	}

	public void addBook(Book b) {
		books.add(b);
		System.out.println("Books added successfully");

	}

	public Book findBook(int id) {
		for (Book b : books) {
			if (b.getId() == id) {
				return b;
			}

		}
		return null;
	}

	public void borrowBook(int id) {
		Book b = findBook(id);
		if (b != null) {
			b.borrowBook();

		}else {
			
		
		System.out.println("Book with ID " + id + " Not found");
		
		
		}
	}
	public void returnBook(int id) {
		Book b=findBook(id);
		if(b !=null) {
			b.returnBook();
		}else {
			System.out.println("Book with ID " + id + " Not found");

		}
		
	}
	public void showAllBooks() {
		if(books.isEmpty()) {
			System.out.println("No books in library ");
			return;

		}
		for(Book b:books) {
			System.out.println(b.toString());

		}
	}

}
