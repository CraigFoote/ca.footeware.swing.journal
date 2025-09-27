/**
 * 
 */
package ca.footeware.swing.journal;

import java.awt.CardLayout;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.WindowConstants;

import com.formdev.flatlaf.intellijthemes.materialthemeuilite.FlatMTGitHubDarkIJTheme;

import ca.footeware.swing.journal.cards.EditorCard;
import ca.footeware.swing.journal.cards.HomeCard;
import ca.footeware.swing.journal.cards.NewCard;
import ca.footeware.swing.journal.cards.OpenCard;

/**
 * 
 */
public class Journal {

	/**
	 * 
	 */
	private static void createAndShowGUI() {
		JFrame frame = new JFrame("Journal");
		frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
		frame.setSize(1000, 1000);
		frame.setLocationRelativeTo(null);

		CardLayout cardLayout = new CardLayout();
		JPanel cards = new JPanel(cardLayout);
		frame.getContentPane().add(cards);

		JPanel homeCard = new HomeCard(cardLayout, cards);
		cards.add(homeCard);
		cardLayout.addLayoutComponent(homeCard, "home-card");

		JPanel newCard = new NewCard(cardLayout, cards);
		cards.add(newCard);
		cardLayout.addLayoutComponent(newCard, "new-card");

		JPanel openCard = new OpenCard(cardLayout, cards);
		cards.add(openCard);
		cardLayout.addLayoutComponent(openCard, "open-card");

		JPanel editorCard = new EditorCard(cardLayout, cards);
		cards.add(editorCard);
		cardLayout.addLayoutComponent(editorCard, "editor-card");

		frame.setVisible(true);
	}

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		FlatMTGitHubDarkIJTheme.setup();
		UIManager.put("PasswordField.showRevealButton", true);
		UIManager.put("Button.buttonType", "roundRect");
		UIManager.put("PasswordField.showCapsLock", true);

//		try {
//			UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
//		} catch (UnsupportedLookAndFeelException | ClassNotFoundException | InstantiationException
//				| IllegalAccessException e) {
//			// handle exception
//		}

		SwingUtilities.invokeLater(Journal::createAndShowGUI);
	}
}
