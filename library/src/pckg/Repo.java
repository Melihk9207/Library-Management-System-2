package pckg;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Repo {

	public Connection getConnected() throws SQLException {
		return DriverManager.getConnection("jdbc:mysql://localhost:3306/library", "root", "gta5oyun");
	}

	public List<Book> getBooks() throws SQLException {
		ArrayList<Book> list = new ArrayList<>();
		String sql = "SELECT isbn, title, author, publication_year, category FROM books ORDER BY title";

		try (Connection con = getConnected();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {
				list.add(new Book(rs.getString("title"), rs.getString("author"), rs.getInt("publication_year"),
						rs.getString("category"), rs.getString("isbn")));
			}
		}
		return list;
	}

	public boolean exists(String isbn) throws SQLException {
		String sql = "SELECT 1 FROM books WHERE isbn=? LIMIT 1";
		try (Connection con = getConnected(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, isbn);
			try (ResultSet rs = ps.executeQuery()) {
				return rs.next();
			}
		}
	}

	public void addBook(Book b) throws SQLException {
		String sql = "INSERT INTO books(isbn, title, author, publication_year, category) VALUES (?,?,?,?,?)";
		try (Connection con = getConnected(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, b.getIsbn());
			ps.setString(2, b.getTitle());
			ps.setString(3, b.getAuthor());
			ps.setInt(4, b.getPublicationYear());
			ps.setString(5, b.getCategory());
			ps.executeUpdate();
		}
	}

	public void updateBook(Book b) throws SQLException {
		String sql = "UPDATE books SET title=?, author=?, publication_year=?, category=? WHERE isbn=?";
		try (Connection con = getConnected(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, b.getTitle());
			ps.setString(2, b.getAuthor());
			ps.setInt(3, b.getPublicationYear());
			ps.setString(4, b.getCategory());
			ps.setString(5, b.getIsbn());
			ps.executeUpdate();
		}
	}

	public void deleteBook(String isbn) throws SQLException {
		String sql = "DELETE FROM books WHERE isbn=?";
		try (Connection con = getConnected(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, isbn);
			ps.executeUpdate();
		}
	}
}