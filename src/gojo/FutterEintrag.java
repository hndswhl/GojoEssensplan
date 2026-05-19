package gojo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Datenmodell für einen Futtereintrag.
 * Speichert Zeitpunkt + Liste der gefütterten Gemüse.
 */
public class FutterEintrag {

    private LocalDateTime zeitpunkt;
    private List<Gemuese> gemueseliste;

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("HH:mm 'Uhr'");

    public FutterEintrag(LocalDateTime zeitpunkt, List<Gemuese> gemueseliste) {
        this.zeitpunkt    = zeitpunkt;
        this.gemueseliste = gemueseliste;
    }

    public LocalDateTime getZeitpunkt()       { return zeitpunkt; }
    public List<Gemuese> getGemueseliste()    { return gemueseliste; }

    public String getZeitpunktFormatiert() {
        return zeitpunkt.format(FORMATTER);
    }

    /** Gibt alle Gemüsenamen kommagetrennt zurück. */
    public String getGemueseAlsText() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < gemueseliste.size(); i++) {
            sb.append(gemueseliste.get(i).getName());
            if (i < gemueseliste.size() - 1) sb.append(", ");
        }
        return sb.toString();
    }
}