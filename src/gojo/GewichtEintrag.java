package gojo;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Datenmodell für einen Gewichtseintrag.
 */
public class GewichtEintrag {

    private LocalDate datum;
    private int grammm; // in Gramm

    private static final DateTimeFormatter FMT =
            DateTimeFormatter.ofPattern("dd.MM.yyyy");

    public GewichtEintrag(LocalDate datum, int gramm) {
        this.datum  = datum;
        this.grammm = gramm;
    }

    public LocalDate getDatum()          { return datum; }
    public int       getGramm()          { return grammm; }
    public String    getDatumFormatiert(){ return datum.format(FMT); }
}