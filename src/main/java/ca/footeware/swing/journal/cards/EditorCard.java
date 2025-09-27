/**
 * 
 */
package ca.footeware.swing.journal.cards;

import java.awt.CardLayout;
import java.awt.Container;
import java.net.URL;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.SpringLayout;

import ca.footeware.swing.journal.Journal;

/**
 * 
 */
public class EditorCard extends JPanel {

	private static final long serialVersionUID = 1L;

	public EditorCard(CardLayout cardLayout, Container parent) {
		super();

		JButton backButton = new JButton();
		URL resource = Journal.class.getResource("/back.png");
		ImageIcon backImage = new ImageIcon(resource);
		backButton.setIcon(backImage);
		backButton.setSize(50, 50);
		backButton.addActionListener(e -> cardLayout.show(parent, "home-card"));
		add(backButton);

		SpringLayout layout = new SpringLayout();

		setLayout(layout);
	}
}
