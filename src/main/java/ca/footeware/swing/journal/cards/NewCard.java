/**
 * 
 */
package ca.footeware.swing.journal.cards;

import java.awt.CardLayout;
import java.awt.Container;
import java.awt.Font;
import java.net.URL;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SpringLayout;

import ca.footeware.swing.journal.Journal;

/**
 * 
 */
public class NewCard extends JPanel {

	private static final long serialVersionUID = 1L;
	private static final String BROWSE = "Browse";
	private JButton browseButton;
	private JTextField nameField;
	private JPasswordField passwordField1;
	private JPasswordField passwordField2;

	public NewCard(CardLayout cardLayout, Container parent) {
		super();

		JButton backButton = new JButton();
		URL resource = Journal.class.getResource("/back.png");
		ImageIcon backImage = new ImageIcon(resource);
		backButton.setIcon(backImage);
		backButton.setSize(50, 50);
		backButton.addActionListener(e -> cardLayout.show(parent, "home-card"));
		add(backButton);

		JLabel headerLabel = new JLabel("Create a new journal.");
		headerLabel.setFont(headerLabel.getFont().deriveFont(Font.BOLD));
		add(headerLabel);

		JLabel locationLabel = new JLabel("Journal location");
		add(locationLabel);

		browseButton = new JButton(BROWSE);
		browseButton.addActionListener(e -> {
			JFileChooser fileChooser = new JFileChooser("Open Journal");
			fileChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
			int returnValue = fileChooser.showOpenDialog(this);
			if (returnValue == JFileChooser.APPROVE_OPTION) {
				browseButton.setText(fileChooser.getSelectedFile().getAbsolutePath());
			} else {
				browseButton.setText(BROWSE);
			}
		});
		add(browseButton);

		JLabel nameLabel = new JLabel("Journal name");
		add(nameLabel);

		nameField = new JTextField();
		add(nameField);

		JLabel passwordLabel1 = new JLabel("Password");
		add(passwordLabel1);

		passwordField1 = new JPasswordField();
		add(passwordField1);

		JLabel passwordLabel2 = new JLabel("Password again");
		add(passwordLabel2);

		passwordField2 = new JPasswordField();
		add(passwordField2);

		JButton createButton = new JButton("Create Journal");
		createButton.addActionListener(e -> {
			if (haveInputs()) {
				Path path = Paths.get(browseButton.getText(), nameField.getText().trim());
				char[] password = passwordField1.getPassword();
				System.err.println("Create journal at " + path + " with password " + new String(password));
			}
		});
		add(createButton);

		SpringLayout layout = new SpringLayout();
		layout.putConstraint(SpringLayout.NORTH, headerLabel, 50, SpringLayout.NORTH, this);
		layout.putConstraint(SpringLayout.HORIZONTAL_CENTER, headerLabel, 0, SpringLayout.HORIZONTAL_CENTER, this);

		layout.putConstraint(SpringLayout.SOUTH, locationLabel, 100, SpringLayout.SOUTH, headerLabel);
		layout.putConstraint(SpringLayout.WEST, locationLabel, 100, SpringLayout.WEST, this);

		layout.putConstraint(SpringLayout.SOUTH, browseButton, 0, SpringLayout.SOUTH, locationLabel);
		layout.putConstraint(SpringLayout.WEST, browseButton, 50, SpringLayout.EAST, locationLabel);
		layout.putConstraint(SpringLayout.EAST, browseButton, -100, SpringLayout.EAST, this);

		layout.putConstraint(SpringLayout.SOUTH, nameLabel, 100, SpringLayout.SOUTH, locationLabel);
		layout.putConstraint(SpringLayout.WEST, nameLabel, 100, SpringLayout.WEST, this);

		layout.putConstraint(SpringLayout.SOUTH, nameField, 0, SpringLayout.SOUTH, nameLabel);
		layout.putConstraint(SpringLayout.WEST, nameField, 50, SpringLayout.EAST, locationLabel);
		layout.putConstraint(SpringLayout.EAST, nameField, -100, SpringLayout.EAST, this);

		layout.putConstraint(SpringLayout.SOUTH, passwordLabel1, 100, SpringLayout.SOUTH, nameLabel);
		layout.putConstraint(SpringLayout.WEST, passwordLabel1, 100, SpringLayout.WEST, this);

		layout.putConstraint(SpringLayout.SOUTH, passwordField1, 0, SpringLayout.SOUTH, passwordLabel1);
		layout.putConstraint(SpringLayout.WEST, passwordField1, 0, SpringLayout.WEST, nameField);
		layout.putConstraint(SpringLayout.EAST, passwordField1, -100, SpringLayout.EAST, this);

		layout.putConstraint(SpringLayout.SOUTH, passwordLabel2, 100, SpringLayout.SOUTH, passwordLabel1);
		layout.putConstraint(SpringLayout.WEST, passwordLabel2, 100, SpringLayout.WEST, this);

		layout.putConstraint(SpringLayout.SOUTH, passwordField2, 0, SpringLayout.SOUTH, passwordLabel2);
		layout.putConstraint(SpringLayout.WEST, passwordField2, 0, SpringLayout.WEST, passwordField1);
		layout.putConstraint(SpringLayout.EAST, passwordField2, -100, SpringLayout.EAST, this);

		layout.putConstraint(SpringLayout.NORTH, createButton, 50, SpringLayout.SOUTH, passwordField2);
		layout.putConstraint(SpringLayout.EAST, createButton, -100, SpringLayout.EAST, this);

		setLayout(layout);
	}

	private boolean haveInputs() {
		return browseButton.getText() != null && !browseButton.getText().equals(BROWSE) && nameField.getText() != null
				&& !nameField.getText().trim().isEmpty() && passwordField1.getPassword() != null
				&& passwordField1.getPassword().length > 0 && passwordField2.getPassword() != null
				&& Arrays.equals(passwordField2.getPassword(), passwordField1.getPassword());
	}
}
