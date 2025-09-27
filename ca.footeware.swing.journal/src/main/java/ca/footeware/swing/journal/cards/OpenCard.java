/**
 * 
 */
package ca.footeware.swing.journal.cards;

import java.awt.CardLayout;
import java.awt.Container;
import java.awt.Font;
import java.net.URL;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.SpringLayout;

import ca.footeware.swing.journal.Journal;

/**
 * The card in the provided {@link CardLayout} with controls to open an existing
 * journal.
 */
public class OpenCard extends JPanel {

	private static final long serialVersionUID = 1L;
	private static final String BROWSE = "Browse";
	private JButton browseButton;
	private JPasswordField passwordField;

	/**
	 * Constructor.
	 * 
	 * @param cardLayout {@link CardLayout}
	 * @param parent     {@link Container}
	 */
	public OpenCard(CardLayout cardLayout, Container parent) {
		super();

		JButton backButton = new JButton();
		URL resource = Journal.class.getResource("/back.png");
		ImageIcon backImage = new ImageIcon(resource);
		backButton.setIcon(backImage);
		backButton.setSize(50, 50);
		backButton.addActionListener(e -> cardLayout.show(parent, "home-card"));
		add(backButton);

		JLabel headerLabel = new JLabel("Open an existing journal.");
		headerLabel.setFont(headerLabel.getFont().deriveFont(Font.BOLD));
		add(headerLabel);

		JLabel locationLabel = new JLabel("Select a Journal");
		add(locationLabel);

		browseButton = new JButton(BROWSE);
		browseButton.addActionListener(e -> {
			JFileChooser fileChooser = new JFileChooser("Open Journal");
			fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
			int returnValue = fileChooser.showOpenDialog(this);
			if (returnValue == JFileChooser.APPROVE_OPTION) {
				browseButton.setText(fileChooser.getSelectedFile().getAbsolutePath());
			} else {
				browseButton.setText(BROWSE);
			}
		});
		add(browseButton);

		JLabel passwordLabel = new JLabel("Password");
		add(passwordLabel);

		passwordField = new JPasswordField();
		add(passwordField);

		JButton openButton = new JButton("Open Journal");
		openButton.addActionListener(e -> {
			if (haveInputs()) {
				String path = browseButton.getText();
				char[] password = passwordField.getPassword();
				System.err.println("Open journal at " + path + " with password " + new String(password));
			}
		});
		add(openButton);

		SpringLayout layout = new SpringLayout();
		layout.putConstraint(SpringLayout.NORTH, headerLabel, 50, SpringLayout.NORTH, this);
		layout.putConstraint(SpringLayout.HORIZONTAL_CENTER, headerLabel, 0, SpringLayout.HORIZONTAL_CENTER, this);

		layout.putConstraint(SpringLayout.SOUTH, locationLabel, 100, SpringLayout.SOUTH, headerLabel);
		layout.putConstraint(SpringLayout.WEST, locationLabel, 100, SpringLayout.WEST, this);

		layout.putConstraint(SpringLayout.SOUTH, browseButton, 0, SpringLayout.SOUTH, locationLabel);
		layout.putConstraint(SpringLayout.WEST, browseButton, 50, SpringLayout.EAST, locationLabel);
		layout.putConstraint(SpringLayout.EAST, browseButton, -100, SpringLayout.EAST, this);
		
		layout.putConstraint(SpringLayout.SOUTH, passwordLabel, 100, SpringLayout.SOUTH, locationLabel);
		layout.putConstraint(SpringLayout.WEST, passwordLabel, 100, SpringLayout.WEST, this);

		layout.putConstraint(SpringLayout.SOUTH, passwordField, 0, SpringLayout.SOUTH, passwordLabel);
		layout.putConstraint(SpringLayout.WEST, passwordField, 0, SpringLayout.WEST, browseButton);
		layout.putConstraint(SpringLayout.EAST, passwordField, -100, SpringLayout.EAST, this);

		layout.putConstraint(SpringLayout.NORTH, openButton, 50, SpringLayout.SOUTH, passwordField);
		layout.putConstraint(SpringLayout.EAST, openButton, -100, SpringLayout.EAST, this);

		setLayout(layout);
	}

	private boolean haveInputs() {
		return browseButton.getText() != null && !browseButton.getText().equals(BROWSE)
				&& passwordField.getPassword() != null && passwordField.getPassword().length > 0;
	}
}