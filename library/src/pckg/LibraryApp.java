package pckg;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.List;

public class LibraryApp extends JFrame {

	private JTextField txtIsbn;
	private JTextField txtTitle;
	private JTextField txtAuthor;
	private JTextField txtYear;
	private JTextField txtCategory;

	private JTextField txtSearch;

	private JComboBox<String> cbSearchBy;
	private JComboBox<String> cbSortBy;

	private DefaultListModel<Book> model;
	private JList<Book> list;

	private final Library library = new Library();
	private final Repo repo = new Repo();
	private final FileManager fm = new FileManager();

	public static void main(String[] args) {
		Login f = new Login();
		f.setVisible(true);
	}

	public LibraryApp(boolean Admin) {
		setTitle("Admin");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1200, 580);

		JPanel contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(12, 12, 12, 12));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblIsbn = new JLabel("ISBN");
		lblIsbn.setBounds(12, 12, 90, 20);
		contentPane.add(lblIsbn);

		txtIsbn = new JTextField();
		txtIsbn.setBounds(110, 12, 250, 24);
		contentPane.add(txtIsbn);

		JLabel lblTitle = new JLabel("Title");
		lblTitle.setBounds(12, 44, 90, 20);
		contentPane.add(lblTitle);

		txtTitle = new JTextField();
		txtTitle.setBounds(110, 44, 250, 24);
		contentPane.add(txtTitle);

		JLabel lblAuthor = new JLabel("Author");
		lblAuthor.setBounds(12, 76, 90, 20);
		contentPane.add(lblAuthor);

		txtAuthor = new JTextField();
		txtAuthor.setBounds(110, 76, 250, 24);
		contentPane.add(txtAuthor);

		JLabel lblYear = new JLabel("Year");
		lblYear.setBounds(12, 108, 90, 20);
		contentPane.add(lblYear);

		txtYear = new JTextField();
		txtYear.setBounds(110, 108, 250, 24);
		contentPane.add(txtYear);

		JLabel lblCategory = new JLabel("Category");
		lblCategory.setBounds(12, 140, 90, 20);
		contentPane.add(lblCategory);

		txtCategory = new JTextField();
		txtCategory.setBounds(110, 140, 250, 24);
		contentPane.add(txtCategory);

		JButton btnAdd = new JButton("Add");
		btnAdd.setBounds(12, 176, 110, 28);
		btnAdd.addActionListener(this::onAdd);
		contentPane.add(btnAdd);

		JButton btnUpdate = new JButton("Update");
		btnUpdate.setBounds(128, 176, 110, 28);
		btnUpdate.addActionListener(this::onUpdate);
		contentPane.add(btnUpdate);

		JButton btnDelete = new JButton("Delete");
		btnDelete.setBounds(244, 176, 116, 28);
		btnDelete.addActionListener(this::onDelete);
		contentPane.add(btnDelete);

		JButton btnClear = new JButton("Clear");
		btnClear.setBounds(12, 210, 348, 28);
		btnClear.addActionListener(e -> clearInputs());
		contentPane.add(btnClear);

		JLabel lblSearch = new JLabel("Search");
		lblSearch.setBounds(12, 256, 90, 20);
		contentPane.add(lblSearch);

		txtSearch = new JTextField();
		txtSearch.setBounds(110, 256, 250, 24);
		contentPane.add(txtSearch);

		cbSearchBy = new JComboBox<>(new String[] { "Title", "Author", "Category", "ISBN" });
		cbSearchBy.setBounds(110, 286, 120, 24);
		contentPane.add(cbSearchBy);

		JButton btnSearch = new JButton("Search");
		btnSearch.setBounds(240, 286, 120, 24);
		btnSearch.addActionListener(e -> onSearch());
		contentPane.add(btnSearch);

		JButton btnShowAll = new JButton("Show All");
		btnShowAll.setBounds(12, 320, 348, 26);
		btnShowAll.addActionListener(e -> loadList(library.getAll()));
		contentPane.add(btnShowAll);

		cbSortBy = new JComboBox<>(new String[] { "Sort: Title", "Sort: Author", "Sort: Year" });
		cbSortBy.setBounds(12, 356, 220, 24);
		contentPane.add(cbSortBy);

		JButton btnSort = new JButton("Sort");
		btnSort.setBounds(240, 356, 120, 24);
		btnSort.addActionListener(e -> onSort());
		contentPane.add(btnSort);

		JButton btnExport = new JButton("Export CSV");
		btnExport.setBounds(12, 392, 170, 28);
		btnExport.addActionListener(e -> onExport());
		contentPane.add(btnExport);

		JButton btnImport = new JButton("Import CSV");
		btnImport.setBounds(190, 392, 170, 28);
		btnImport.addActionListener(e -> onImport());
		contentPane.add(btnImport);

		JButton btnReloadDb = new JButton("Reload DB");
		btnReloadDb.setBounds(12, 426, 348, 28);
		btnReloadDb.addActionListener(e -> reloadFromDb());
		contentPane.add(btnReloadDb);

		model = new DefaultListModel<>();
		list = new JList<>(model);
		JScrollPane sp = new JScrollPane(list);
		sp.setBounds(380, 12, 790, 522);
		contentPane.add(sp);

		list.addListSelectionListener(e -> {
			if (e.getValueIsAdjusting())
				return;
			Book b = list.getSelectedValue();
			if (b == null)
				return;
			txtIsbn.setText(b.getIsbn());
			txtTitle.setText(b.getTitle());
			txtAuthor.setText(b.getAuthor());
			txtYear.setText(String.valueOf(b.getPublicationYear()));
			txtCategory.setText(b.getCategory());
			txtIsbn.setEditable(false);
		});

		reloadFromDb();
	}

	private void reloadFromDb() {
		try {
			library.setAll(repo.getBooks());
			loadList(library.getAll());
			clearInputs();
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, ex.getMessage());
		}
	}

	private void loadList(List<Book> books) {
		model.removeAllElements();
		for (Book b : books)
			model.addElement(b);
	}

	private void onAdd(ActionEvent e) {
		try {
			String isbn = txtIsbn.getText().trim();
			String title = txtTitle.getText().trim();
			String author = txtAuthor.getText().trim();
			String category = txtCategory.getText().trim();
			int year = parseYear(txtYear.getText().trim());

			if (isbn.isEmpty() || title.isEmpty() || author.isEmpty() || category.isEmpty()) {
				JOptionPane.showMessageDialog(this, "Fill all fields.");
				return;
			}

			if (library.findByIsbn(isbn) != null) {
				JOptionPane.showMessageDialog(this, "Duplicate ISBN.");
				return;
			}

			if (repo.exists(isbn)) {
				JOptionPane.showMessageDialog(this, "Duplicate ISBN in DB.");
				return;
			}

			Book b = new Book(title, author, year, category, isbn);
			repo.addBook(b);
			library.add(b);

			loadList(library.getAll());
			clearInputs();
			JOptionPane.showMessageDialog(this, "Added.");
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, ex.getMessage());
		}
	}

	private void onUpdate(ActionEvent e) {
		try {
			String isbn = txtIsbn.getText().trim();
			if (isbn.isEmpty() || txtIsbn.isEditable()) {
				JOptionPane.showMessageDialog(this, "Select a book from the list.");
				return;
			}

			String title = txtTitle.getText().trim();
			String author = txtAuthor.getText().trim();
			String category = txtCategory.getText().trim();
			int year = parseYear(txtYear.getText().trim());

			if (title.isEmpty() || author.isEmpty() || category.isEmpty()) {
				JOptionPane.showMessageDialog(this, "Fill all fields.");
				return;
			}

			Book b = new Book(title, author, year, category, isbn);
			repo.updateBook(b);
			library.update(isbn, title, author, year, category);

			loadList(library.getAll());
			JOptionPane.showMessageDialog(this, "Updated.");
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, ex.getMessage());
		}
	}

	private void onDelete(ActionEvent e) {
		try {
			Book selected = list.getSelectedValue();
			if (selected == null) {
				JOptionPane.showMessageDialog(this, "Select a book from the list.");
				return;
			}

			int c = JOptionPane.showConfirmDialog(this, "Delete: " + selected.getIsbn() + " ?", "Confirm",
					JOptionPane.YES_NO_OPTION);
			if (c != JOptionPane.YES_OPTION)
				return;

			repo.deleteBook(selected.getIsbn());
			library.removeByIsbn(selected.getIsbn());

			loadList(library.getAll());
			clearInputs();
			JOptionPane.showMessageDialog(this, "Deleted.");
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, ex.getMessage());
		}
	}

	private void onSearch() {
		String q = txtSearch.getText().trim();
		if (q.isEmpty()) {
			loadList(library.getAll());
			return;
		}

		String field = cbSearchBy.getSelectedItem().toString();
		loadList(library.search(field, q));
	}

	private void onSort() {
		String m = cbSortBy.getSelectedItem().toString();
		if (m.contains("Title"))
			library.sort("Title");
		else if (m.contains("Author"))
			library.sort("Author");
		else
			library.sort("Year");
		loadList(library.getAll());
	}

	private void onExport() {
		JFileChooser fc = new JFileChooser();
		int r = fc.showSaveDialog(this);
		if (r != JFileChooser.APPROVE_OPTION)
			return;
		try {
			fm.exportCsv(library.getAll(), fc.getSelectedFile().getAbsolutePath());
			JOptionPane.showMessageDialog(this, "Exported.");
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, ex.getMessage());
		}
	}

	private void onImport() {
		JFileChooser fc = new JFileChooser();
		int r = fc.showOpenDialog(this);
		if (r != JFileChooser.APPROVE_OPTION)
			return;

		try {
			List<Book> incoming = fm.importCsv(fc.getSelectedFile().getAbsolutePath());
			int added = 0;
			int skipped = 0;

			for (Book b : incoming) {
				try {
					if (library.findByIsbn(b.getIsbn()) != null) {
						skipped++;
						continue;
					}
					if (repo.exists(b.getIsbn())) {
						skipped++;
						continue;
					}
					repo.addBook(b);
					library.add(b);
					added++;
				} catch (Exception ex) {
					skipped++;
				}
			}

			loadList(library.getAll());
			JOptionPane.showMessageDialog(this, "Import done. "+ added + " Skipped = " + skipped);
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, ex.getMessage());
		}
	}

	private void clearInputs() {
		txtIsbn.setText("");
		txtTitle.setText("");
		txtAuthor.setText("");
		txtYear.setText("");
		txtCategory.setText("");
		txtIsbn.setEditable(true);
		list.clearSelection();
	}

	private int parseYear(String s) {
		int y;
		try {
			y = Integer.parseInt(s);
		} catch (Exception e) {
			throw new IllegalArgumentException("Year must be a number.");
		}
		if (y < 0 || y > 3000)
			throw new IllegalArgumentException("Year out of range.");
		return y;
	}
}