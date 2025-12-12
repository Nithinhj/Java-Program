package library;

public class Book {
	private int id;
	private String title;
	private String author;
	private boolean isAvailable;

	public Book(int id, String title, String author) {
		this.id = id;
		this.author = author;
		this.title = title;
		this.isAvailable = true;
	}

	public int getId() {
		return id;
	}

	public String getTitle() {
		return title;
	}

	public String getAuthor() {
		return author;
	}

	public boolean isAvailable() {
		return isAvailable;
	}

	@Override
	public String toString() {
		return "Book [id=" + id + ", title=" + title + ", author=" + author + ", isAvailable=" + isAvailable + "]";
	}

	public void borrowBook() {
		if (isAvailable == true) {
			isAvailable = false;
			System.out.println("Book borrowed successfully");

		} else {
			System.out.println("Book is already Borrowed");

		}
	}

	public void returnBook() {
		if (isAvailable == false) {
			isAvailable = true;
			System.out.println("Boook returned successfully");

		} else {
			System.out.println("Boook is not borrowed");
		}
	}

}
