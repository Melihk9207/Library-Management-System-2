package pckg;

import java.util.ArrayList;
import java.util.List;

public class Library {

	private ArrayList<Book> books = new ArrayList<>();

	public List<Book> getAll() {
		return books;
	}

	public void setAll(List<Book> list) {
		books.clear();
		books.addAll(list);
	}

	public void add(Book b) {
		books.add(b);
	}

	public void removeByIsbn(String isbn) {
		for (int i = 0; i < books.size(); i++) {
			if (books.get(i).getIsbn().equals(isbn)) {
				books.remove(i);
				return;
			}
		}
	}

	public Book findByIsbn(String isbn) {
		for (Book b : books) {
			if (b.getIsbn().equals(isbn))
				return b;
		}
		return null;
	}

	public void update(String isbn, String title, String author, int year, String category) {
		Book b = findByIsbn(isbn);
		if (b == null)
			return;
		b.setTitle(title);
		b.setAuthor(author);
		b.setPublicationYear(year);
		b.setCategory(category);
	}
	
	
	//q = query
	public List<Book> search(String field, String q) {
		ArrayList<Book> out = new ArrayList<>();
		String s = q.toLowerCase();

		for (Book b : books) {
			if (field.equals("Title") && b.getTitle().toLowerCase().contains(s))
				out.add(b);
			else if (field.equals("Author") && b.getAuthor().toLowerCase().contains(s))
				out.add(b);
			else if (field.equals("Category") && b.getCategory().toLowerCase().contains(s))
				out.add(b);
			else if (field.equals("ISBN") && b.getIsbn().contains(q))
				out.add(b);
		}
		return out;
	}

	public void sort(String mode) {
		if (books.size() < 2)
			return;

		boolean swapped = true;
		while (swapped) {
			swapped = false;

			for (int i = 0; i < books.size() - 1; i++) {
				Book a = books.get(i);
				Book b = books.get(i + 1);

				int cmp = 0;

				if (mode.contains("Title")) {
					cmp = a.getTitle().compareToIgnoreCase(b.getTitle());
				} else if (mode.contains("Author")) {
					cmp = a.getAuthor().compareToIgnoreCase(b.getAuthor());
				} else {
					cmp = a.getPublicationYear() - b.getPublicationYear();
				}

				if (cmp > 0) {
					books.set(i, b);
					books.set(i + 1, a);
					swapped = true;
				}
			}
		}
	}
}