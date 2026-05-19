package gojo;

public class Gemuese {
    private String name;
    private Ampelfarbe farbe;
    private String hinweis;

    public Gemuese(String name, Ampelfarbe farbe, String hinweis) {
        this.name    = name;
        this.farbe   = farbe;
        this.hinweis = hinweis;
    }

    public String     getName()    { return name; }
    public Ampelfarbe getFarbe()   { return farbe; }
    public String     getHinweis() { return hinweis; }

    @Override
    public String toString() {
        return name + " [" + farbe + "] - " + hinweis;
    }
}