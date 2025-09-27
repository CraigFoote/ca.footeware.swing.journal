package ca.footeware.swing.journal.cards;

import java.awt.CardLayout;
import java.awt.Container;
import java.net.URL;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SpringLayout;

import ca.footeware.swing.journal.Journal;

/**
 * The initial card in the provided {@link CardLayout}.
 */
public class HomeCard extends JPanel {

	private static final long serialVersionUID = 1L;

	/**
	 * Constructor.
	 * 
	 * @param cardLayout {@link CardLayout}
	 * @param parent     {@link Container}
	 */
	public HomeCard(CardLayout cardLayout, Container parent) {
		super();

		URL resource = Journal.class.getResource("/journal.png");
		ImageIcon journalImage = new ImageIcon(resource);
		JLabel label = new JLabel(journalImage);
		add(label);

		resource = Journal.class.getResource("/new-document.png");
		JButton newButton = new JButton(new ImageIcon(resource));
		newButton.setText("New");
		newButton.addActionListener(e -> cardLayout.show(parent, "new-card"));
		add(newButton);

		resource = Journal.class.getResource("/open-document.png");
		JButton openButton = new JButton(new ImageIcon(resource));
		openButton.setText("Open");
		openButton.addActionListener(e -> cardLayout.show(parent, "open-card"));
		add(openButton);

		SpringLayout layout = new SpringLayout();
		layout.putConstraint(SpringLayout.NORTH, label, 50, SpringLayout.NORTH, this);
		layout.putConstraint(SpringLayout.HORIZONTAL_CENTER, label, 0, SpringLayout.HORIZONTAL_CENTER, this);

		layout.putConstraint(SpringLayout.NORTH, newButton, 100, SpringLayout.SOUTH, label);
		layout.putConstraint(SpringLayout.SOUTH, newButton, 200, SpringLayout.SOUTH, label);
		layout.putConstraint(SpringLayout.EAST, newButton, 100, SpringLayout.EAST, label);
		layout.putConstraint(SpringLayout.HORIZONTAL_CENTER, newButton, 0, SpringLayout.HORIZONTAL_CENTER, this);

		layout.putConstraint(SpringLayout.NORTH, openButton, 50, SpringLayout.SOUTH, newButton);
		layout.putConstraint(SpringLayout.SOUTH, openButton, 350, SpringLayout.SOUTH, label);
		layout.putConstraint(SpringLayout.EAST, openButton, 100, SpringLayout.EAST, label);
		layout.putConstraint(SpringLayout.HORIZONTAL_CENTER, openButton, 0, SpringLayout.HORIZONTAL_CENTER, this);

		setLayout(layout);
	}
}
