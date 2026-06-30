package projects.libraryManagementSystem;

public interface LibraryMethods {
	
	void addBook(int bookId,Book book);
	void updateBook (int bookid, Book book);
	void deleteBook (int bookId);
	void displayAll();
	void searchBook(Integer bookId);

}
