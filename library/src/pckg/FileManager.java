package pckg;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class FileManager {

	public void exportCsv(List<Book> books, String path) throws IOException {
		BufferedWriter bw = new BufferedWriter(
				new OutputStreamWriter(new FileOutputStream(path), StandardCharsets.UTF_8));
		for (Book b : books) {
			bw.write(b.getIsbn() + "," + b.getTitle() + "," + b.getAuthor() + "," + b.getPublicationYear() + ","
					+ b.getCategory());
			bw.newLine();
		}
		bw.close();
	}

	public List<Book> importCsv(String path) throws IOException {
		ArrayList<Book> list = new ArrayList<>();
		BufferedReader br = new BufferedReader(
				new InputStreamReader(new FileInputStream(path), StandardCharsets.UTF_8));

		String line;
		while ((line = br.readLine()) != null) {
			if (line.trim().isEmpty())
				continue;

			String[] p = line.split(",");
			if (p.length < 5)
				continue;

			String isbn = p[0].trim();
			String title = p[1].trim();
			String author = p[2].trim();

			int year;
			try {
				year = Integer.parseInt(p[3].trim());
			} catch (Exception e) {
				continue;
			}

			String category = p[4].trim();

			if (isbn.isEmpty() || title.isEmpty() || author.isEmpty() || category.isEmpty())
				continue;

			list.add(new Book(title, author, year, category, isbn));
		}

		br.close();
		return list;
	}
}