package pckg;

import javax.swing.*;

public class Login extends JFrame {

	private JTextField txtUsername;
	private JPasswordField txtPassword;

	public static void main(String[] args) {
		Login f = new Login();
		f.setVisible(true);
	}

	public Login() {
		setTitle("Login");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 420, 230);
		setLayout(null);

		JLabel lblU = new JLabel("Username");
		lblU.setBounds(20, 30, 100, 22);
		add(lblU);

		txtUsername = new JTextField();
		txtUsername.setBounds(120, 30, 260, 24);
		add(txtUsername);

		JLabel lblP = new JLabel("Password");
		lblP.setBounds(20, 70, 100, 22);
		add(lblP);

		txtPassword = new JPasswordField();
		txtPassword.setBounds(120, 70, 260, 24);
		add(txtPassword);

		JButton btnLogin = new JButton("Login");
		btnLogin.setBounds(120, 120, 120, 32);
		btnLogin.addActionListener(e -> doLogin());
		add(btnLogin);

		JButton btnExit = new JButton("Exit");
		btnExit.setBounds(260, 120, 120, 32);
		btnExit.addActionListener(e -> System.exit(0));
		add(btnExit);
	}

	private void doLogin() {
		String u = txtUsername.getText().trim();
		String p = new String(txtPassword.getPassword());

		if (u.equals("admin") && p.equals("admin123")) {
			LibraryApp app = new LibraryApp(true);
			app.setVisible(true);
			dispose();
			return;
		}

		if (u.equals("user") && p.equals("user123")) {
			Normal_User app = new Normal_User();
			app.setVisible(true);
			dispose();
			return;
		}

		JOptionPane.showMessageDialog(this, "Wrong username or password.");
		txtPassword.setText("");
	}
}