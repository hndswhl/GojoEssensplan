package gojo;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

/**
 * Gewicht-Tab:
 * - Liniendiagramm der Gewichtskurve
 * - Ausklappbare Eintrags-Liste
 * - Tägliches Eintragen mit Validierung
 * - Warnungen bei starker Ab-/Zunahme (Ausnahme: unter 7 Monate, schwanger)
 */
public class GewichtPanel extends JPanel {

    private List<GewichtEintrag> eintraege = new ArrayList<>();
    private JPanel    diagrammPanel;
    private JPanel    listePanel;
    private boolean   listeAusgeklappt = false;
    private JButton   toggleListeBtn;

    // Ausnahme-Flags (später aus Profil befüllt)
    private boolean istBaby      = false;  // TODO: aus Profil lesen (Alter < 7 Monate)
    private boolean istSchwanger = false;  // TODO: aus Profil lesen

    private static final Color BG         = new Color(247, 246, 242);
    private static final Color SURFACE    = new Color(255, 253, 248);
    private static final Color SURFACE2   = new Color(242, 238, 230);
    private static final Color BORDER_COL = new Color(40, 37, 29, 40);
    private static final Color GRUEN      = new Color(62, 125, 58);
    private static final Color GRUEN_SOFT = new Color(223, 238, 218);
    private static final Color ROT        = new Color(181, 50, 50);
    private static final Color GELB       = new Color(196, 127, 0);
    private static final Color TEXT       = new Color(40, 37, 29);
    private static final Color MUTED      = new Color(111, 106, 96);

    public GewichtPanel() {
        setBackground(BG);
        setLayout(new BorderLayout(0, 0));
        setBorder(new EmptyBorder(16, 16, 16, 16));

        // Beispieldaten für Vorschau
        eintraege.add(new GewichtEintrag(LocalDate.now().minusDays(60), 1800));
        eintraege.add(new GewichtEintrag(LocalDate.now().minusDays(45), 1820));
        eintraege.add(new GewichtEintrag(LocalDate.now().minusDays(30), 1850));
        eintraege.add(new GewichtEintrag(LocalDate.now().minusDays(15), 1870));
        eintraege.add(new GewichtEintrag(LocalDate.now().minusDays(5),  1890));
        eintraege.add(new GewichtEintrag(LocalDate.now(),               1910));

        add(buildTopBar(),      BorderLayout.NORTH);
        add(buildMittePanel(),  BorderLayout.CENTER);
        add(buildEintragenBtn(),BorderLayout.SOUTH);
    }

    // ── Titel ──────────────────────────────────────────────────────
    private JPanel buildTopBar() {
        JPanel p = new JPanel(new BorderLayout());
        p.setOpaque(false);
        p.setBorder(new EmptyBorder(0, 0, 14, 0));

        JLabel titel = new JLabel("⚖️  Gojos Gewicht");
        titel.setFont(new Font("Serif", Font.BOLD, 20));
        titel.setForeground(TEXT);
        p.add(titel, BorderLayout.WEST);

        // Aktuelles Gewicht rechts
        if (!eintraege.isEmpty()) {
            GewichtEintrag letzter = eintraege.get(eintraege.size() - 1);
            JLabel aktuell = new JLabel(letzter.getGramm() + " g");
            aktuell.setFont(new Font("SansSerif", Font.BOLD, 15));
            aktuell.setForeground(GRUEN);
            p.add(aktuell, BorderLayout.EAST);
        }

        return p;
    }

    // ── Mitte: Diagramm + ausklappbare Liste ───────────────────────
    private JPanel buildMittePanel() {
        JPanel wrapper = new JPanel();
        wrapper.setLayout(new BoxLayout(wrapper, BoxLayout.Y_AXIS));
        wrapper.setOpaque(false);

        // Diagramm-Karte
        diagrammPanel = new DiagrammPanel();
        diagrammPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        diagrammPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 220));

        wrapper.add(diagrammPanel);
        wrapper.add(Box.createVerticalStrut(12));

        // Toggle-Button für Liste
        toggleListeBtn = new JButton("▶  Alle Einträge anzeigen") {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(SURFACE2);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        toggleListeBtn.setForeground(MUTED);
        toggleListeBtn.setFont(new Font("SansSerif", Font.BOLD, 13));
        toggleListeBtn.setOpaque(false);
        toggleListeBtn.setContentAreaFilled(false);
        toggleListeBtn.setBorderPainted(false);
        toggleListeBtn.setFocusPainted(false);
        toggleListeBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        toggleListeBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        toggleListeBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        toggleListeBtn.addActionListener(e -> toggleListe(wrapper));

        wrapper.add(toggleListeBtn);
        wrapper.add(Box.createVerticalStrut(6));

        // Eintrags-Liste (zunächst unsichtbar)
        listePanel = new JPanel();
        listePanel.setLayout(new BoxLayout(listePanel, BoxLayout.Y_AXIS));
        listePanel.setOpaque(false);
        listePanel.setVisible(false);
        listePanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        aktualisiereListePanel();

        wrapper.add(listePanel);

        // Scroll-Wrapper
        JScrollPane scroll = new JScrollPane(wrapper);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(12);
        scroll.setBackground(BG);

        JPanel outer = new JPanel(new BorderLayout());
        outer.setOpaque(false);
        outer.add(scroll, BorderLayout.CENTER);
        return outer;
    }

    private void toggleListe(JPanel wrapper) {
        listeAusgeklappt = !listeAusgeklappt;
        listePanel.setVisible(listeAusgeklappt);
        toggleListeBtn.setText(listeAusgeklappt
                ? "▼  Einträge ausblenden"
                : "▶  Alle Einträge anzeigen");
        wrapper.revalidate();
        wrapper.repaint();
    }

    private void aktualisiereListePanel() {
        listePanel.removeAll();
        // Neueste zuerst
        for (int i = eintraege.size() - 1; i >= 0; i--) {
            GewichtEintrag e = eintraege.get(i);
            JPanel zeile = buildListeZeile(e, i);
            listePanel.add(zeile);
            listePanel.add(Box.createVerticalStrut(5));
        }
        listePanel.revalidate();
        listePanel.repaint();
    }

    private JPanel buildListeZeile(GewichtEintrag e, int index) {
        JPanel zeile = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(SURFACE);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);
                g2.setColor(BORDER_COL);
                g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 14, 14);
                g2.dispose();
            }
        };
        zeile.setLayout(new BorderLayout());
        zeile.setOpaque(false);
        zeile.setBorder(new EmptyBorder(10, 14, 10, 14));
        zeile.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));

        JLabel datum = new JLabel(e.getDatumFormatiert());
        datum.setFont(new Font("SansSerif", Font.PLAIN, 13));
        datum.setForeground(MUTED);

        JLabel gewicht = new JLabel(e.getGramm() + " g");
        gewicht.setFont(new Font("SansSerif", Font.BOLD, 14));
        gewicht.setForeground(TEXT);

        // Differenz zum Voreintrag
        if (index > 0) {
            int diff = e.getGramm() - eintraege.get(index - 1).getGramm();
            String diffText = (diff >= 0 ? "+" : "") + diff + " g";
            Color diffColor = diff > 0 ? GRUEN : diff < 0 ? ROT : MUTED;
            JLabel diffLabel = new JLabel(diffText);
            diffLabel.setFont(new Font("SansSerif", Font.BOLD, 12));
            diffLabel.setForeground(diffColor);
            JPanel rechts = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
            rechts.setOpaque(false);
            rechts.add(diffLabel);
            rechts.add(gewicht);
            zeile.add(rechts, BorderLayout.EAST);
        } else {
            zeile.add(gewicht, BorderLayout.EAST);
        }

        zeile.add(datum, BorderLayout.WEST);
        return zeile;
    }

    // ── "Gewicht eintragen"-Button ─────────────────────────────────
    private JPanel buildEintragenBtn() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        panel.setBorder(new EmptyBorder(12, 0, 0, 0));

        JButton btn = new JButton("➕  Gewicht eintragen") {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);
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
        btn.addActionListener(e -> gewichtEintragen());

        panel.add(btn, BorderLayout.CENTER);
        return panel;
    }

    // ── Gewicht eintragen + Validierung ───────────────────────────
    private void gewichtEintragen() {
        JFrame parent = (JFrame) SwingUtilities.getWindowAncestor(this);

        // Eingabe-Dialog
        String eingabe = JOptionPane.showInputDialog(
                parent,
                "Gojos aktuelles Gewicht in Gramm:",
                "Gewicht eintragen",
                JOptionPane.PLAIN_MESSAGE);

        if (eingabe == null || eingabe.trim().isEmpty()) return;

        int neuesGewicht;
        try {
            neuesGewicht = Integer.parseInt(eingabe.trim());
            if (neuesGewicht < 200 || neuesGewicht > 8000) {
                JOptionPane.showMessageDialog(parent,
                        "Bitte ein realistisches Gewicht zwischen 200 und 8000 Gramm eingeben.",
                        "Ungültige Eingabe", JOptionPane.WARNING_MESSAGE);
                return;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(parent,
                    "Bitte nur Zahlen eingeben (z.B. 1850).",
                    "Ungültige Eingabe", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // ── Prüfung: Tagesdifferenz > 100g ────────────────────────
        if (!eintraege.isEmpty()) {
            GewichtEintrag letzter = eintraege.get(eintraege.size() - 1);
            long tageAbstand = ChronoUnit.DAYS.between(letzter.getDatum(), LocalDate.now());

            if (tageAbstand <= 1) {
                int diff = Math.abs(neuesGewicht - letzter.getGramm());
                if (diff > 100) {
                    int antwort = JOptionPane.showConfirmDialog(parent,
                            "<html><b>Ungewöhnliche Abweichung!</b><br><br>"
                            + "Das eingegebene Gewicht weicht um <b>" + diff + " g</b> vom gestrigen Eintrag ab.<br>"
                            + "Ein solcher Unterschied innerhalb eines Tages ist ungewöhnlich.<br><br>"
                            + "Bist du sicher, dass " + neuesGewicht + " g korrekt ist?</html>",
                            "Gewicht prüfen", JOptionPane.YES_NO_OPTION,
                            JOptionPane.WARNING_MESSAGE);
                    if (antwort != JOptionPane.YES_OPTION) return;
                }
            }
        }

        // Eintrag speichern
        eintraege.add(new GewichtEintrag(LocalDate.now(), neuesGewicht));

        // ── Warnungen (nur wenn KEIN Baby und NICHT schwanger) ─────
        if (!istBaby && !istSchwanger) {
            pruefeGewichtsverlauf(parent, neuesGewicht);
        }

        // UI aktualisieren
        aktualisiereListePanel();
        diagrammPanel.repaint();
        revalidate();
        repaint();
    }

    private void pruefeGewichtsverlauf(JFrame parent, int neuesGewicht) {
        LocalDate dreiMonateHer = LocalDate.now().minusDays(90);

        // Letzten Eintrag vor 3 Monaten suchen
        GewichtEintrag referenz = null;
        for (GewichtEintrag e : eintraege) {
            if (!e.getDatum().isAfter(dreiMonateHer)) {
                referenz = e;
            }
        }
        if (referenz == null) return;

        int differenz = neuesGewicht - referenz.getGramm();

        if (differenz <= -200) {
            // Starke Abnahme → Tierarzt!
            JOptionPane.showMessageDialog(parent,
                    "<html><b>⚠️ Achtung: Starke Gewichtsabnahme!</b><br><br>"
                    + "Gojo hat in den letzten 3 Monaten <b>" + Math.abs(differenz) + " g</b> abgenommen.<br>"
                    + "Eine Abnahme von mehr als 200 g ist ein Warnsignal.<br><br>"
                    + "<b>Bitte suche einen Tierarzt auf!</b></html>",
                    "Gewichtswarnung", JOptionPane.WARNING_MESSAGE);

        } else if (differenz >= 500) {
            // Starke Zunahme → artgerecht ernähren!
            JOptionPane.showMessageDialog(parent,
                    "<html><b>⚠️ Achtung: Starke Gewichtszunahme!</b><br><br>"
                    + "Gojo hat in den letzten 3 Monaten <b>" + differenz + " g</b> zugenommen.<br>"
                    + "Eine Zunahme von mehr als 500 g kann auf Übergewicht hinweisen.<br><br>"
                    + "Bitte achte auf eine <b>artgerechte Ernährung</b>.<br>"
                    + "<i>(Energiewerte der Gemüse folgen im nächsten Update)</i></html>",
                    "Gewichtswarnung", JOptionPane.WARNING_MESSAGE);
        }
    }

    // ══════════════════════════════════════════════════════════════
    // Innere Klasse: Liniendiagramm
    // ══════════════════════════════════════════════════════════════
    private class DiagrammPanel extends JPanel {

        public DiagrammPanel() {
            setOpaque(false);
            setPreferredSize(new Dimension(0, 200));
            setBorder(new EmptyBorder(0, 0, 0, 0));
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();
            int pad = 40;

            // Hintergrund-Karte
            g2.setColor(SURFACE);
            g2.fillRoundRect(0, 0, w, h, 20, 20);
            g2.setColor(BORDER_COL);
            g2.drawRoundRect(0, 0, w - 1, h - 1, 20, 20);

            if (eintraege.size() < 2) {
                g2.setColor(MUTED);
                g2.setFont(new Font("SansSerif", Font.PLAIN, 13));
                String msg = "Noch zu wenig Daten für ein Diagramm";
                FontMetrics fm = g2.getFontMetrics();
                g2.drawString(msg, (w - fm.stringWidth(msg)) / 2, h / 2);
                g2.dispose();
                return;
            }

            // Min/Max bestimmen
            int minG = eintraege.stream().mapToInt(GewichtEintrag::getGramm).min().orElse(0);
            int maxG = eintraege.stream().mapToInt(GewichtEintrag::getGramm).max().orElse(1);
            int spanne = Math.max(maxG - minG, 100); // mind. 100g Spanne
            minG = Math.max(0, minG - 50);

            int plotW = w - 2 * pad;
            int plotH = h - 2 * pad;

            // Hilfslinien
            g2.setColor(new Color(40, 37, 29, 18));
            g2.setStroke(new BasicStroke(1f, BasicStroke.CAP_BUTT,
                    BasicStroke.JOIN_ROUND, 0, new float[]{4, 4}, 0));
            for (int i = 0; i <= 4; i++) {
                int y = pad + plotH * i / 4;
                g2.drawLine(pad, y, w - pad, y);
                int gramm = maxG + 50 - (spanne + 100) * i / 4;
                g2.setColor(MUTED);
                g2.setFont(new Font("SansSerif", Font.PLAIN, 10));
                g2.drawString(gramm + "g", 2, y + 4);
                g2.setColor(new Color(40, 37, 29, 18));
            }

            // Punkte berechnen
            int n = eintraege.size();
            int[] xs = new int[n];
            int[] ys = new int[n];
            for (int i = 0; i < n; i++) {
                xs[i] = pad + plotW * i / Math.max(n - 1, 1);
                ys[i] = pad + plotH - (int)((eintraege.get(i).getGramm() - minG)
                        * (double) plotH / (spanne + 100));
            }

            // Fläche unter Kurve (Gradient)
            g2.setStroke(new BasicStroke(1f));
            Polygon poly = new Polygon();
            poly.addPoint(xs[0], pad + plotH);
            for (int i = 0; i < n; i++) poly.addPoint(xs[i], ys[i]);
            poly.addPoint(xs[n - 1], pad + plotH);
            GradientPaint gradient = new GradientPaint(
                    0, pad, new Color(62, 125, 58, 60),
                    0, pad + plotH, new Color(62, 125, 58, 0));
            g2.setPaint(gradient);
            g2.fillPolygon(poly);

            // Linie
            g2.setColor(GRUEN);
            g2.setStroke(new BasicStroke(2.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            for (int i = 0; i < n - 1; i++) {
                g2.drawLine(xs[i], ys[i], xs[i + 1], ys[i + 1]);
            }

            // Punkte
            for (int i = 0; i < n; i++) {
                g2.setColor(SURFACE);
                g2.fillOval(xs[i] - 5, ys[i] - 5, 10, 10);
                g2.setColor(GRUEN);
                g2.setStroke(new BasicStroke(2f));
                g2.drawOval(xs[i] - 5, ys[i] - 5, 10, 10);
            }

            g2.dispose();
        }
    }

    // Setter für spätere Profil-Anbindung
    public void setIstBaby(boolean b)      { this.istBaby      = b; }
    public void setIstSchwanger(boolean b) { this.istSchwanger = b; }
}