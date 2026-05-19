package gojo;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.RenderingHints;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;

/**
 * Hauptfenster der App "Gojos Essensplan".
 */
public class MainFrame extends JFrame implements NavigationListener {

	private FutterplanService service;
	private JLabel naechstePortionLabel;
	private JLabel uhrzeitLabel;
	private JLabel zutatenLabel;
	private JTabbedPane tabs;

	public MainFrame(FutterplanService service) {
		this.service = service;

		setTitle("Gojos Essensplan");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(460, 700);
		setMinimumSize(new Dimension(400, 600));
		setLocationRelativeTo(null);

		getContentPane().setBackground(new Color(247, 246, 242));
		getContentPane().setLayout(new BorderLayout());

		tabs = new JTabbedPane(JTabbedPane.BOTTOM);
		tabs.setBackground(new Color(247, 246, 242));
		tabs.setFont(new Font("SansSerif", Font.PLAIN, 13));

		tabs.addTab("🏠 Start", createStartPanel());
		tabs.addTab("🥬 Plan", new PlanPanel(this));
		tabs.addTab("📝 Notizen", createPlatzhalterPanel("Notizen"));
		tabs.addTab("⚖️ Gewicht", new GewichtPanel());

		getContentPane().add(tabs, BorderLayout.CENTER);
	}

	/** NavigationListener: schaltet auf den gewünschten Tab um. */
	@Override
	public void zeigeTab(int index) {
		tabs.setSelectedIndex(index);
	}

	// ----------------------------------------------------------
	// START-PANEL
	// ----------------------------------------------------------
	private JPanel createStartPanel() {
		JPanel outer = new JPanel();
		outer.setLayout(new BoxLayout(outer, BoxLayout.Y_AXIS));
		outer.setBackground(new Color(247, 246, 242));
		outer.setBorder(new EmptyBorder(16, 16, 16, 16));

		outer.add(createHeroPanel());
		outer.add(Box.createVerticalStrut(14));
		outer.add(createHeutePanel());
		outer.add(Box.createVerticalStrut(14));
		outer.add(createNaechstePortionPanel());
		outer.add(Box.createVerticalGlue());

		return outer;
	}

	// ----------------------------------------------------------
	// HERO-PANEL
	// ----------------------------------------------------------
	private JPanel createHeroPanel() {
		JPanel hero = new JPanel() {
			@Override
			protected void paintComponent(Graphics g) {
				Graphics2D g2 = (Graphics2D) g.create();
				g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
				g2.setColor(new Color(62, 125, 58));
				g2.fillRoundRect(0, 0, getWidth(), getHeight(), 24, 24);
				g2.dispose();
			}
		};
		hero.setLayout(new BoxLayout(hero, BoxLayout.Y_AXIS));
		hero.setOpaque(false);
		hero.setBorder(new EmptyBorder(20, 20, 20, 20));
		hero.setMaximumSize(new Dimension(Integer.MAX_VALUE, 210));
		hero.setAlignmentX(Component.LEFT_ALIGNMENT);

		JLabel tag = new JLabel("🐰  Heute frisch geplant");
		tag.setForeground(new Color(220, 240, 220));
		tag.setFont(new Font("SansSerif", Font.PLAIN, 12));
		tag.setAlignmentX(Component.LEFT_ALIGNMENT);

		JLabel titel = new JLabel("<html><b>Futterplan für Gojo<br>auf einen Blick</b></html>");
		titel.setForeground(Color.WHITE);
		titel.setFont(new Font("Serif", Font.BOLD, 22));
		titel.setAlignmentX(Component.LEFT_ALIGNMENT);

		JLabel sub = new JLabel("<html><span style='color:#ddf0dd;font-size:11px;'>"
				+ "Gemüse, Kräuter, Heu und Erinnerungen.</span></html>");
		sub.setAlignmentX(Component.LEFT_ALIGNMENT);

		JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
		btnPanel.setOpaque(false);
		btnPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

		// "Plan öffnen" → navigiert zu Tab 1 (Plan)
		JButton btnPlan = createHeroButton("Plan öffnen");
		btnPlan.addActionListener(e -> zeigeTab(1));

		// "Notiz ansehen" → navigiert zu Tab 2 (Notizen)
		JButton btnNotiz = createHeroButton("Notiz ansehen");
		btnNotiz.addActionListener(e -> zeigeTab(2));

		btnPanel.add(btnPlan);
		btnPanel.add(Box.createHorizontalStrut(10));
		btnPanel.add(btnNotiz);

		hero.add(tag);
		hero.add(Box.createVerticalStrut(10));
		hero.add(titel);
		hero.add(Box.createVerticalStrut(8));
		hero.add(sub);
		hero.add(Box.createVerticalStrut(14));
		hero.add(btnPanel);

		return hero;
	}

	private JButton createHeroButton(String text) {
		JButton btn = new JButton(text) {
			@Override
			protected void paintComponent(Graphics g) {
				Graphics2D g2 = (Graphics2D) g.create();
				g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
				g2.setColor(new Color(255, 253, 248, 220));
				g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
				g2.dispose();
				super.paintComponent(g);
			}
		};
		btn.setForeground(new Color(62, 125, 58));
		btn.setFont(new Font("SansSerif", Font.BOLD, 13));
		btn.setOpaque(false);
		btn.setContentAreaFilled(false);
		btn.setBorderPainted(false);
		btn.setFocusPainted(false);
		// macOS-Aqua-L&F erzwingt sonst große Insets → Text-Truncation ("...").
		btn.setMargin(new Insets(0, 0, 0, 0));
		btn.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
		btn.setPreferredSize(new Dimension(130, 38));
		btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		return btn;
	}

	// ----------------------------------------------------------
	// HEUTE-PANEL
	// ----------------------------------------------------------
	private JPanel createHeutePanel() {
		JPanel wrapper = new JPanel(new BorderLayout());
		wrapper.setOpaque(false);
		wrapper.setMaximumSize(new Dimension(Integer.MAX_VALUE, 115));
		wrapper.setAlignmentX(Component.LEFT_ALIGNMENT);

		JLabel header = new JLabel("Heute");
		header.setFont(new Font("SansSerif", Font.BOLD, 16));
		header.setBorder(new EmptyBorder(0, 0, 8, 0));
		wrapper.add(header, BorderLayout.NORTH);

		JPanel cards = new JPanel(new GridLayout(1, 3, 10, 0));
		cards.setOpaque(false);
		cards.add(createStatCard("Heu", "Immer"));
		cards.add(createStatCard("Frischfutter", "2x"));
		cards.add(createStatCard("Wasser", "Neu"));
		wrapper.add(cards, BorderLayout.CENTER);

		return wrapper;
	}

	private JPanel createStatCard(String label, String value) {
		JPanel card = new JPanel() {
			@Override
			protected void paintComponent(Graphics g) {
				Graphics2D g2 = (Graphics2D) g.create();
				g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
				g2.setColor(new Color(255, 253, 248));
				g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
				g2.setColor(new Color(40, 37, 29, 30));
				g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 20, 20);
				g2.dispose();
			}
		};
		card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
		card.setOpaque(false);
		card.setBorder(new EmptyBorder(12, 14, 12, 14));

		JLabel lbl = new JLabel(label);
		lbl.setFont(new Font("SansSerif", Font.PLAIN, 11));
		lbl.setForeground(new Color(111, 106, 96));

		JLabel val = new JLabel(value);
		val.setFont(new Font("SansSerif", Font.BOLD, 17));
		val.setForeground(new Color(40, 37, 29));

		card.add(lbl);
		card.add(Box.createVerticalStrut(4));
		card.add(val);
		return card;
	}

	// ----------------------------------------------------------
	// NÄCHSTE PORTION
	// ----------------------------------------------------------
	private JPanel createNaechstePortionPanel() {
		JPanel wrapper = new JPanel(new BorderLayout());
		wrapper.setOpaque(false);
		wrapper.setAlignmentX(Component.LEFT_ALIGNMENT);

		JLabel header = new JLabel("Nächste Portion");
		header.setFont(new Font("SansSerif", Font.BOLD, 16));
		header.setBorder(new EmptyBorder(0, 0, 8, 0));
		wrapper.add(header, BorderLayout.NORTH);

		JPanel card = new JPanel() {
			@Override
			protected void paintComponent(Graphics g) {
				Graphics2D g2 = (Graphics2D) g.create();
				g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
				g2.setColor(new Color(255, 253, 248));
				g2.fillRoundRect(0, 0, getWidth(), getHeight(), 24, 24);
				g2.setColor(new Color(40, 37, 29, 30));
				g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 24, 24);
				g2.dispose();
			}
		};
		card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
		card.setOpaque(false);
		card.setBorder(new EmptyBorder(16, 18, 16, 18));

		Portion p = service.getNaechstePortion();

		uhrzeitLabel = new JLabel(p != null ? "🕐  " + p.getUhrzeit() : "🕐  Keine Uhrzeit verfügbar");
		uhrzeitLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
		uhrzeitLabel.setForeground(new Color(62, 125, 58));

		naechstePortionLabel = new JLabel(p != null ? p.getName() : "Noch keine Portion geplant");
		naechstePortionLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
		naechstePortionLabel.setForeground(new Color(40, 37, 29));

		zutatenLabel = new JLabel(
				"<html>" + (p != null ? p.getZutaten() : "<i>— Daten werden später aus der Datenbank geladen —</i>")
						+ "</html>");
		zutatenLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
		zutatenLabel.setForeground(new Color(111, 106, 96));

		card.add(uhrzeitLabel);
		card.add(Box.createVerticalStrut(6));
		card.add(naechstePortionLabel);
		card.add(Box.createVerticalStrut(6));
		card.add(zutatenLabel);

		wrapper.add(card, BorderLayout.CENTER);
		return wrapper;
	}

	// ----------------------------------------------------------
	// PLATZHALTER
	// ----------------------------------------------------------
	private JPanel createPlatzhalterPanel(String name) {
		JPanel p = new JPanel(new GridBagLayout());
		p.setBackground(new Color(247, 246, 242));
		JLabel lbl = new JLabel("📌  " + name + " — kommt noch");
		lbl.setFont(new Font("SansSerif", Font.PLAIN, 15));
		lbl.setForeground(new Color(111, 106, 96));
		p.add(lbl);
		return p;
	}

	// ----------------------------------------------------------
	// MAIN
	// ----------------------------------------------------------
	public static void main(String[] args) {
		try {
			UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
		} catch (Exception e) {
			e.printStackTrace();
		}

		SwingUtilities.invokeLater(() -> {
			FutterplanService service = new FutterplanServiceImpl();
			MainFrame frame = new MainFrame(service);
			frame.setVisible(true);
		});
	}
}