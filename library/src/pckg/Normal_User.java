package pckg;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.util.List;

public class Normal_User extends JFrame {

	private JTextField txtSearch;
	private JComboBox<String> cbSearchBy;
	private JComboBox<String> cbSortBy;

	private DefaultListModel<Book> model;
	private JList<Book> list;

	private final Library library = new Library();
	private final Repo repo = new Repo();

	public Normal_User() {
		setTitle("Normal_User");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1100, 580);

		JPanel contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(12, 12, 12, 12));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblSearch = new JLabel("Search");
		lblSearch.setBounds(12, 12, 90, 20);
		contentPane.add(lblSearch);

		txtSearch = new JTextField();
		txtSearch.setBounds(110, 12, 250, 24);
		contentPane.add(txtSearch);

		cbSearchBy = new JComboBox<>(new String[] { "Title", "Author", "Category", "ISBN" });
		cbSearchBy.setBounds(110, 42, 120, 24);
		contentPane.add(cbSearchBy);

		JButton btnSearch = new JButton("Search");
		btnSearch.setBounds(240, 42, 120, 24);
		btnSearch.addActionListener(e -> onSearch());
		contentPane.add(btnSearch);

		JButton btnShowAll = new JButton("Show All");
		btnShowAll.setBounds(12, 76, 348, 26);
		btnShowAll.addActionListener(e -> loadList(library.getAll()));
		contentPane.add(btnShowAll);

		cbSortBy = new JComboBox<>(new String[] { "Sort: Title", "Sort: Author", "Sort: Year" });
		cbSortBy.setBounds(12, 112, 220, 24);
		contentPane.add(cbSortBy);

		JButton btnSort = new JButton("Sort");
		btnSort.setBounds(240, 112, 120, 24);
		btnSort.addActionListener(e -> onSort());
		contentPane.add(btnSort);

		model = new DefaultListModel<>();
		list = new JList<>(model);
		JScrollPane sp = new JScrollPane(list);
		sp.setBounds(380, 12, 690, 502);
		contentPane.add(sp);

		reloadFromDb();
	}

	private void reloadFromDb() {
		try {
			library.setAll(repo.getBooks());
			loadList(library.getAll());
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, ex.getMessage());
		}
	}

	private void loadList(List<Book> books) {
		model.removeAllElements();
		for (Book b : books)
			model.addElement(b);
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
		String selected = cbSortBy.getSelectedItem().toString();
		library.sort(selected);
		loadList(library.getAll());
	}
}