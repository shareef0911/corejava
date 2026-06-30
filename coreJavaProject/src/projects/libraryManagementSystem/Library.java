package projects.libraryManagementSystem;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class Library implements LibraryMethods{
	
	Map <Integer,Book> books = new LinkedHashMap<>();
	
	public void addBook(int bookId,Book book) {
		if(books.containsKey(bookId)) {
			System.out.println("Book Already in Library");
			return;
		}else {
			books.put(bookId,book);
			System.out.println(bookId+" Book Added Succuessfully");
		}
		
	}
	
	public void updateBook (int bookid, Book book) {
		if(books.containsKey(bookid)) {
			books.put(bookid,book);
			System.out.println(bookid+" Book Updated !!");
		}else {
			System.out.println(bookid+" Book not Found");
			return;
		}
	}
	
	public void deleteBook (int bookId) {
		if(books.containsKey(bookId)) {
			books.remove(bookId);
			System.out.println(bookId+" Book Removed Successfully");
		}else {
			System.out.println(bookId+" Book not Found");
			return;
		}
	}
	public void displayAll() {
		Set<Entry<Integer,Book>> entries = books.entrySet();
		for(Entry<Integer,Book> en : entries) {
			System.out.println("Book ID : "+en.getKey() + " | Book Details : "+en.getValue());
		}
	}
	public void searchBook(Integer bookId) {
	    if (books.containsKey(bookId)) {
	        System.out.println("Book ID : " + bookId +
	                           " | Book Details : " + books.get(bookId));
	    } else {
	        System.out.println("Book Not Found");
	    }
	}

}
