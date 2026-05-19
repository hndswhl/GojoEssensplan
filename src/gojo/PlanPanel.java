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
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.RenderingHints;

import javax.swing.BorderFactory;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

/**
 * Plan-Tab: Wochentabs + Einträge pro Tag + "Jetzt füttern"-Button.
 */
public class PlanPanel extends JPanel {

	// Einträge pro Wochentag (1=Mo ... 7=So)
	private Map<Integer, List<FutterEintrag>> eintraege = new HashMap<>();
	private int aktiverTag;

	private JPanel eintraegePanel;
	private JButton[] tagButtons = new JButton[7];

	private static final Color SURFACE = new Color(255, 253, 248);
	private static final Color SURFACE2 = new Color(242, 238, 230);
	private static final Color BG = new Color(247, 246, 242);
	private static final Color BORDER_COL = new Color(40, 37, 29, 30);
	private static final Color GRUEN = new Color(62, 125, 58);
	private static final Color GRUEN_BG = new Color(223, 238, 218);
	private static final Color GRUEN_TEXT = new Color(30, 77, 27);
	private static final Color GELB_BG = new Color(253, 240, 196);
	private static final Color GELB_TEXT = new Color(122, 79, 0);
	private static final Color ROT_BG = new Color(253, 224, 224);
	private static final Color ROT_TEXT = new Color(122, 26, 26);

	private static final String[] TAG_KURZ = { "Mo", "Di", "Mi", "Do", "Fr", "Sa", "So" };

	public PlanPanel(JFrame parentFrame) {
		setBackground(BG);
		setLayout(new BorderLayout(0, 0));
		setBorder(new EmptyBorder(16, 16, 16, 16));

		// Heute als aktiven Tag setzen
		aktiverTag = LocalDateTime.now().getDayOfWeek().getValue(); // 1=Mo...7=So

		// Einträge-Map initialisieren
		for (int i = 1; i <= 7; i++)
			eintraege.put(i, new ArrayList<>());

		add(buildTopBar(parentFrame), BorderLayout.NORTH);

		// Mitte: Scrollbarer Einträgbereich
		eintraegePanel = new JPanel();
		eintraegePanel.setLayout(new BoxLayout(eintraegePanel, BoxLayout.Y_AXIS));
		eintraegePanel.setBackground(BG);

		JScrollPane scroll = new JScrollPane(eintraegePanel);
		scroll.setBorder(null);
		scroll.getVerticalScrollBar().setUnitIncrement(12);
		scroll.setBackground(BG);
		add(scroll, BorderLayout.CENTER);

		add(buildBottomBar(parentFrame), BorderLayout.SOUTH);

		aktualisiereEintraege();
	}

	// ── Topbar: Titel + Wochentabs ─────────────────────────────────
	private JPanel buildTopBar(JFrame parent) {
		JPanel wrapper = new JPanel();
		wrapper.setLayout(new BoxLayout(wrapper, BoxLayout.Y_AXIS));
		wrapper.setOpaque(false);

		// Titel: HTML-Wrapper umgeht macOS-Emoji-Glitch, der bei reinem
		// Text mit führendem Emoji das Trailing-Text-Segment verschluckt.
		JLabel titel = new JLabel("<html>🥬 Futterplan</html>");
		titel.setFont(new Font("Serif", Font.BOLD, 20));
		titel.setAlignmentX(Component.LEFT_ALIGNMENT);
		titel.setBorder(new EmptyBorder(0, 0, 12, 0));
		wrapper.add(titel);

		// Wochentabs
		JPanel tabs = new JPanel(new GridLayout(1, 7, 6, 0));
		tabs.setOpaque(false);
		tabs.setAlignmentX(Component.LEFT_ALIGNMENT);
		tabs.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));

		for (int i = 0; i < 7; i++) {
			final int tag = i + 1;
			JButton btn = new JButton(TAG_KURZ[i]) {
				@Override
				protected void paintComponent(Graphics g) {
					Graphics2D g2 = (Graphics2D) g.create();
					g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
					g2.setColor(tag == aktiverTag ? GRUEN : SURFACE2);
					g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
					g2.dispose();
					super.paintComponent(g);
				}
			};
			btn.setForeground(tag == aktiverTag ? Color.WHITE : new Color(111, 106, 96));
			btn.setFont(new Font("SansSerif", Font.BOLD, 12));
			btn.setOpaque(false);
			btn.setContentAreaFilled(false);
			btn.setBorderPainted(false);
			btn.setFocusPainted(false);
			// macOS-Aqua-L&F erzwingt sonst große Insets → Text-Truncation ("...").
			btn.setMargin(new Insets(0, 0, 0, 0));
			btn.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
			btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
			btn.addActionListener(e -> {
				aktiverTag = tag;
				aktualisiereTabFarben();
				aktualisiereEintraege();
			});
			tagButtons[i] = btn;
			tabs.add(btn);
		}
		wrapper.add(tabs);
		wrapper.add(Box.createVerticalStrut(14));
		return wrapper;
	}

	// ── Einträge anzeigen ──────────────────────────────────────────
	private void aktualisiereEintraege() {
		eintraegePanel.removeAll();
		List<FutterEintrag> liste = eintraege.get(aktiverTag);

		if (liste == null || liste.isEmpty()) {
			JPanel empty = new JPanel(new BorderLayout());
			empty.setOpaque(false);
			JLabel lbl = new JLabel(
					"<html><center>🐰<br><br>Noch nichts gefüttert heute.<br>Tippe auf \"Jetzt füttern\"!</center></html>",
					SwingConstants.CENTER);
			lbl.setFont(new Font("SansSerif", Font.PLAIN, 14));
			lbl.setForeground(new Color(111, 106, 96));
			empty.add(lbl, BorderLayout.CENTER);
			eintraegePanel.add(empty);
		} else {
			for (FutterEintrag eintrag : liste) {
				eintraegePanel.add(buildEintragCard(eintrag));
				eintraegePanel.add(Box.createVerticalStrut(10));
			}
		}

		eintraegePanel.revalidate();
		eintraegePanel.repaint();
	}

	private JPanel buildEintragCard(FutterEintrag eintrag) {
		JPanel card = new JPanel() {
			@Override
			protected void paintComponent(Graphics g) {
				Graphics2D g2 = (Graphics2D) g.create();
				g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
				g2.setColor(SURFACE);
				g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
				g2.setColor(BORDER_COL);
				g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 20, 20);
				g2.dispose();
			}
		};
		card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
		card.setOpaque(false);
		card.setBorder(new EmptyBorder(12, 14, 12, 14));
		card.setAlignmentX(Component.LEFT_ALIGNMENT);
		card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 999));

		JLabel zeit = new JLabel("🕐  " + eintrag.getZeitpunktFormatiert());
		zeit.setFont(new Font("SansSerif", Font.PLAIN, 11));
		zeit.setForeground(new Color(111, 106, 96));

		// Chips
		JPanel chips = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 3));
		chips.setOpaque(false);
		chips.setAlignmentX(Component.LEFT_ALIGNMENT);
		for (Gemuese g : eintrag.getGemueseliste()) {
			chips.add(buildChip(g));
		}

		card.add(zeit);
		card.add(Box.createVerticalStrut(6));
		card.add(chips);
		return card;
	}

	private JLabel buildChip(Gemuese g) {
		Color bg, fg;
		switch (g.getFarbe()) {
		case GRUEN:
			bg = GRUEN_BG;
			fg = GRUEN_TEXT;
			break;
		case GELB:
			bg = GELB_BG;
			fg = GELB_TEXT;
			break;
		default:
			bg = ROT_BG;
			fg = ROT_TEXT;
			break;
		}
		JLabel chip = new JLabel(g.getName()) {
			@Override
			protected void paintComponent(Graphics g2) {
				Graphics2D g = (Graphics2D) g2.create();
				g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
				g.setColor(bg);
				g.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
				g.dispose();
				super.paintComponent(g2);
			}
		};
		chip.setFont(new Font("SansSerif", Font.BOLD, 11));
		chip.setForeground(fg);
		chip.setOpaque(false);
		chip.setBorder(new EmptyBorder(4, 10, 4, 10));
		return chip;
	}

	// ── "Jetzt füttern"-Button unten ──────────────────────────────
	private JPanel buildBottomBar(JFrame parentFrame) {
		JPanel panel = new JPanel(new BorderLayout());
		panel.setOpaque(false);
		panel.setBorder(new EmptyBorder(12, 0, 0, 0));

		JButton btn = new JButton("🐰  Jetzt füttern") {
			@Override
			protected void paintComponent(Graphics g) {
				Graphics2D g2 = (Graphics2D) g.create();
				g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
				g2.setColor(GRUEN);
				g2.fillRoundRect(0, 0, getWidth(), getHeight(), 16, 16);
				g2.dispose();
				super.paintComponent(g);
			}
		};
		btn.setForeground(Color.WHITE);
		btn.setFont(new Font("SansSerif", Font.BOLD, 15));
		btn.setOpaque(false);
		btn.setContentAreaFilled(false);
		btn.setBorderPainted(false);
		btn.setFocusPainted(false);
		btn.setPreferredSize(new Dimension(0, 48));
		btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

		btn.addActionListener(e -> {
			AuswahlDialog dialog = new AuswahlDialog(parentFrame);
			dialog.setVisible(true);

			if (dialog.wurdeBestaetigt() && !dialog.getAusgewaehlte().isEmpty()) {
				FutterEintrag eintrag = new FutterEintrag(LocalDateTime.now(), dialog.getAusgewaehlte());
				eintraege.get(aktiverTag).add(eintrag);
				aktualisiereEintraege();
			}
		});

		panel.add(btn, BorderLayout.CENTER);
		return panel;
	}

	// ── Tab-Farben aktualisieren ───────────────────────────────────
	private void aktualisiereTabFarben() {
		for (int i = 0; i < 7; i++) {
			final int tag = i + 1;
			tagButtons[i].setForeground(tag == aktiverTag ? Color.WHITE : new Color(111, 106, 96));
			tagButtons[i].repaint();
		}
	}
}