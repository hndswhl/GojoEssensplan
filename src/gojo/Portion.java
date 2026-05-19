package gojo;

/**
 * Datenmodell für eine Futterportion.
 * Wird später mit der Datenbank befüllt.
 */
public class Portion {
    private String name;
    private String uhrzeit;
    private String zutaten;

    public Portion(String name, String uhrzeit, String zutaten) {
        this.name = name;
        this.uhrzeit = uhrzeit;
        this.zutaten = zutaten;
    }

    public String getName()    { return name; }
    public String getUhrzeit() { return uhrzeit; }
    public String getZutaten() { return zutaten; }
}