package gojo;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Dialog zur Auswahl von Gemüse für eine Fütterung.
 * Öffnet sich wenn "Jetzt füttern" gedrückt wird.
 */
public class AuswahlDialog extends JDialog {

    private List<Gemuese> ausgewaehlte = new ArrayList<>();
    private boolean bestaetigt = false;

    private JTextField suchfeld;
    private JPanel gemuesePanel;
    private JButton bestaetigenBtn;
    private List<GemueseButton> alleButtons = new ArrayList<>();

    // Ampelfarben
    private static final Color GRUEN_BG   = new Color(223, 238, 218);
    private static final Color GRUEN_TEXT = new Color(30,  77, 27);
    private static final Color GELB_BG    = new Color(253, 240, 196);
    private static final Color GELB_TEXT  = new Color(122, 79,  0);
    private static final Color ROT_BG     = new Color(253, 224, 224);
    private static final Color ROT_TEXT   = new Color(122, 26,  26);
    private static final Color SURFACE    = new Color(255, 253, 248);
    private static final Color BORDER_COL = new Color(40, 37, 29, 30);

    public AuswahlDialog(JFrame parent) {
        super(parent, "Was frisst Gojo gerade? 🥗", true);
        setSize(420, 580);
        setLocationRelativeTo(parent);
        setResizable(false);
        getContentPane().setBackground(SURFACE);
        getContentPane().setLayout(new BorderLayout(0, 0));

        getContentPane().add(buildTopPanel(),    BorderLayout.NORTH);
        getContentPane().add(buildScrollPanel(), BorderLayout.CENTER);
        getContentPane().add(buildBottomPanel(), BorderLayout.SOUTH);
    }

    // ── Suchfeld oben ──────────────────────────────────────────────
    private JPanel buildTopPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(SURFACE);
        panel.setBorder(new EmptyBorder(16, 16, 8, 16));

        JLabel titel = new JLabel("Was frisst Gojo gerade? 🥗");
        titel.setFont(new Font("SansSerif", Font.BOLD, 16));
        titel.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Legende
        JPanel legende = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        legende.setOpaque(false);
        legende.setAlignmentX(Component.LEFT_ALIGNMENT);
        legende.add(legendeChip("● Bedenkenlos", GRUEN_TEXT));
        legende.add(legendeChip("● Eingeschränkt", GELB_TEXT));
        legende.add(legendeChip("● Meiden", ROT_TEXT));

        // Suchfeld
        suchfeld = new JTextField();
        suchfeld.setFont(new Font("SansSerif", Font.PLAIN, 14));
        suchfeld.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        suchfeld.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(40, 37, 29, 60), 1, true),
                new EmptyBorder(6, 10, 6, 10)));
        suchfeld.setAlignmentX(Component.LEFT_ALIGNMENT);
        suchfeld.putClientProperty("JTextField.placeholderText", "🔍  Gemüse suchen...");

        suchfeld.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e)  { filterButtons(); }
            public void removeUpdate(DocumentEvent e)  { filterButtons(); }
            public void changedUpdate(DocumentEvent e) { filterButtons(); }
        });

        panel.add(titel);
        panel.add(Box.createVerticalStrut(8));
        panel.add(legende);
        panel.add(Box.createVerticalStrut(10));
        panel.add(suchfeld);

        return panel;
    }

    private JLabel legendeChip(String text, Color farbe) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("SansSerif", Font.PLAIN, 11));
        l.setForeground(farbe);
        return l;
    }

    // ── Scrollbarer Gemüse-Bereich ─────────────────────────────────
    private JScrollPane buildScrollPanel() {
        gemuesePanel = new JPanel();
        gemuesePanel.setLayout(new BoxLayout(gemuesePanel, BoxLayout.Y_AXIS));
        gemuesePanel.setBackground(SURFACE);
        gemuesePanel.setBorder(new EmptyBorder(4, 16, 8, 16));

        ladeAlleButtons();

        JScrollPane scroll = new JScrollPane(gemuesePanel);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(12);
        return scroll;
    }

    private void ladeAlleButtons() {
        gemuesePanel.removeAll();
        alleButtons.clear();

        List<Gemuese> alle = GemueseDB.getAlle();
        // Erst GRÜN, dann GELB, dann ROT
        alleButtons.addAll(buildButtonsFor(GemueseDB.getByFarbe(Ampelfarbe.GRUEN)));
        alleButtons.addAll(buildButtonsFor(GemueseDB.getByFarbe(Ampelfarbe.GELB)));
        alleButtons.addAll(buildButtonsFor(GemueseDB.getByFarbe(Ampelfarbe.ROT)));

        for (GemueseButton gb : alleButtons) {
            gemuesePanel.add(gb);
            gemuesePanel.add(Box.createVerticalStrut(5));
        }
        gemuesePanel.revalidate();
        gemuesePanel.repaint();
    }

    private List<GemueseButton> buildButtonsFor(List<Gemuese> liste) {
        List<GemueseButton> result = new ArrayList<>();
        for (Gemuese g : liste) {
            GemueseButton btn = new GemueseButton(g);
            btn.addActionListener(e -> toggleAuswahl(btn));
            result.add(btn);
        }
        return result;
    }

    private void toggleAuswahl(GemueseButton btn) {
        if (ausgewaehlte.contains(btn.getGemuese())) {
            ausgewaehlte.remove(btn.getGemuese());
            btn.setSelected(false);
        } else {
            ausgewaehlte.add(btn.getGemuese());
            btn.setSelected(true);
        }
        aktualisiereBestaetigenBtn();
    }

    private void filterButtons() {
        String suche = suchfeld.getText().toLowerCase().trim();
        gemuesePanel.removeAll();
        for (GemueseButton gb : alleButtons) {
            if (suche.isEmpty() || gb.getGemuese().getName().toLowerCase().contains(suche)) {
                gemuesePanel.add(gb);
                gemuesePanel.add(Box.createVerticalStrut(5));
            }
        }
        gemuesePanel.revalidate();
        gemuesePanel.repaint();
    }

    // ── Bestätigen-Button unten ────────────────────────────────────
    private JPanel buildBottomPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(SURFACE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, BORDER_COL),
                new EmptyBorder(12, 16, 16, 16)));

        bestaetigenBtn = new JButton("Zum Plan hinzufügen") {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(isEnabled() ? new Color(62, 125, 58) : new Color(180, 180, 180));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        bestaetigenBtn.setForeground(Color.WHITE);
        bestaetigenBtn.setFont(new Font("SansSerif", Font.BOLD, 14));
        bestaetigenBtn.setOpaque(false);
        bestaetigenBtn.setContentAreaFilled(false);
        bestaetigenBtn.setBorderPainted(false);
        bestaetigenBtn.setFocusPainted(false);
        bestaetigenBtn.setPreferredSize(new Dimension(0, 46));
        bestaetigenBtn.setEnabled(false);
        bestaetigenBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        bestaetigenBtn.addActionListener(e -> {
            bestaetigt = true;
            dispose();
        });

        panel.add(bestaetigenBtn, BorderLayout.CENTER);
        return panel;
    }

    private void aktualisiereBestaetigenBtn() {
        int n = ausgewaehlte.size();
        bestaetigenBtn.setEnabled(n > 0);
        bestaetigenBtn.setText(n > 0
                ? "✅ Zum Plan hinzufügen (" + n + " ausgewählt)"
                : "Zum Plan hinzufügen");
        bestaetigenBtn.repaint();
    }

    // ── Getter für Ergebnis ────────────────────────────────────────
    public boolean wurdeBestaetigt()        { return bestaetigt; }
    public List<Gemuese> getAusgewaehlte() { return ausgewaehlte; }


    // ══════════════════════════════════════════════════════════════
    // Innere Klasse: Gemüse-Button mit Ampelfarbe
    // ══════════════════════════════════════════════════════════════
    private class GemueseButton extends JButton {

        private Gemuese gemuese;
        private boolean selected = false;
        private Color bgColor;
        private Color textColor;

        public GemueseButton(Gemuese g) {
            this.gemuese = g;

            switch (g.getFarbe()) {
                case GRUEN: bgColor = GRUEN_BG; textColor = GRUEN_TEXT; break;
                case GELB:  bgColor = GELB_BG;  textColor = GELB_TEXT;  break;
                default:    bgColor = ROT_BG;   textColor = ROT_TEXT;   break;
            }

            setFont(new Font("SansSerif", Font.BOLD, 13));
            setForeground(textColor);
            setOpaque(false);
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFocusPainted(false);
            setHorizontalAlignment(SwingConstants.LEFT);
            setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
            setPreferredSize(new Dimension(0, 40));
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            setToolTipText(g.getHinweis());

            updateText();
        }

        private void updateText() {
            setText((selected ? "✓  " : "     ") + gemuese.getName());
        }

        public void setSelected(boolean sel) {
            this.selected = sel;
            updateText();
            repaint();
        }

        public Gemuese getGemuese() { return gemuese; }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(bgColor);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
            if (selected) {
                g2.setColor(textColor);
                g2.setStroke(new BasicStroke(2f));
                g2.drawRoundRect(1, 1, getWidth() - 2, getHeight() - 2, 10, 10);
            }
            g2.dispose();
            super.paintComponent(g);
        }
    }
}