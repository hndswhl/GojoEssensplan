package gojo;

import java.util.ArrayList;
import java.util.List;

/**
 * In-Memory-Datenbank aller Gemüsesorten für Kaninchen. Quelle:
 * kaninchenwiese.de/ernaehrung/futterlisten/gemueseliste/
 *
 * GRUEN = bedenkenlos / sehr gut geeignet GELB = mit Einschränkungen /
 * gelegentlich / kleine Mengen ROT = ungeeignet, giftig oder kritisch
 */
public class GemueseDB {

	private static final List<Gemuese> LISTE = new ArrayList<>();

	static {
		// ---- ROT ----
		add("Avocado", Ampelfarbe.ROT, "Giftverdacht – lieber weglassen");
		add("Kartoffel", Ampelfarbe.ROT, "Solanin, roh schwer verdaulich – meiden");

		// ---- GELB ----
		add("Artischocke", Ampelfarbe.GELB, "Frisch, kleine Mengen; im Glas verboten");
		add("Aubergine", Ampelfarbe.GELB, "Selten, klein; Grün + unreife Stellen weglassen");
		add("Bambus", Ampelfarbe.GELB, "Gartenbambus ok; Gluecksbambus GIFTIG!");
		add("Bohnen", Ampelfarbe.GELB, "Gelegentlich, klein; kein Hauptfutter");
		add("Champignon", Ampelfarbe.GELB, "Umstritten – wenn, nur sehr wenig");
		add("Chili", Ampelfarbe.GELB, "Sehr scharf, Kleinstmengen; hat Heilwirkung");
		add("Erbsenschoten", Ampelfarbe.GELB, "Kein Hauptfutter; im Gemisch gelegentlich ok");
		add("Feldsalat", Ampelfarbe.GELB, "Wintersalat; Akzeptanz schwankend");
		add("Frühlingszwiebel", Ampelfarbe.GELB, "Sehr scharf, Kleinstmengen; heilend");
		add("Futtermais", Ampelfarbe.GELB, "Blätter gut; Körner/Zuckermais nur saisonal wenig");
		add("Gurke", Ampelfarbe.GELB, "Kleine Mengen ok; viel davon -> Matschkot");
		add("Ingwer", Ampelfarbe.GELB, "Sehr scharf; im Krankheitsfall heilend");
		add("Knoblauch", Ampelfarbe.GELB, "Sehr scharf, Kleinstmengen; heilend");
		add("Kürbis", Ampelfarbe.GELB, "Wenig gefressen, ungiftig; gut für Winter");
		add("Kurkuma", Ampelfarbe.GELB, "Heilpflanze, entzündungshemmend; schlechte Akzeptanz");
		add("Lauch", Ampelfarbe.GELB, "Sehr scharf, kaum gefressen; Kleinstmengen");
		add("Lauchzwiebeln", Ampelfarbe.GELB, "Sehr scharf; Kleinstmengen, selektiv");
		add("Meerrettich", Ampelfarbe.GELB, "Sehr scharf; heilend bei Entzündungen");
		add("Olive", Ampelfarbe.GELB, "Nur frisch; sehr fettreich, nur gelegentlich");
		add("Paprika", Ampelfarbe.GELB, "Wenig gefressen; grüner Stunk weglassen");
		add("Pilze", Ampelfarbe.GELB, "Umstritten – wenn, nur sehr wenig");
		add("Radieschen", Ampelfarbe.GELB, "Scharf, kleine Mengen; Blätter sehr gut");
		add("Rhabarber", Ampelfarbe.GELB, "Hohe Oxalsäure; in kleinen Mengen im Gemisch ok");
		add("Rettich", Ampelfarbe.GELB, "Scharf, wenig; Rettichgrün sehr gut");
		add("Rotkohl", Ampelfarbe.GELB, "Langsam anfüttern; schlechte Akzeptanz");
		add("Schalotten", Ampelfarbe.GELB, "Sehr scharf, Kleinstmengen");
		add("Schwarzwurzel", Ampelfarbe.GELB, "Kaum gefressen; wenn sie wollen, ok");
		add("Spargel", Ampelfarbe.GELB, "Wenn gefressen ok; schlechte Akzeptanz");
		add("Süßkartoffel", Ampelfarbe.GELB, "Energiereich; gesundes Kraftfutter, kleine Mengen");
		add("Tomate", Ampelfarbe.GELB, "Wasserreich -> Matschkot; Grün solaninreich");
		add("Topinambur", Ampelfarbe.GELB, "Knollen energiereich; Blätter wenig gefressen");
		add("Zucchini", Ampelfarbe.GELB, "Kann angeboten werden; schlechte Akzeptanz");
		add("Zwiebeln", Ampelfarbe.GELB, "Sehr scharf, kaum gefressen; Kleinstmengen");

		// ---- GRUEN ----
		add("Bataviasalat", Ampelfarbe.GRUEN, "Gut; äußere Blätter entfernen");
		add("Blattspinat", Ampelfarbe.GRUEN, "Beliebt; Oxalsäure → im Gemisch");
		add("Bleichsellerie", Ampelfarbe.GRUEN, "Blattreich, gut verträglich; ideal bei empf. Verdauung");
		add("Blumenkohl", Ampelfarbe.GRUEN, "Sehr beliebt; langsam anfüttern");
		add("Blumenkohlblätter", Ampelfarbe.GRUEN, "Gut; langsam anfüttern");
		add("Braunkohl / Grünkohl", Ampelfarbe.GRUEN, "Ideales Winterfutter; sehr energiereich");
		add("Brokkoli", Ampelfarbe.GRUEN, "Sehr beliebt, gut verträglich; langsam anfüttern");
		add("Castel Franco", Ampelfarbe.GRUEN, "Bittersalat, ideal; gut bei empf. Verdauung");
		add("Chicoree", Ampelfarbe.GRUEN, "Bitterstoffe stabilisieren Verdauung; sehr gut");
		add("Chinakohl", Ampelfarbe.GRUEN, "Gut verträglich; langsam anfüttern");
		add("Eichblattsalat", Ampelfarbe.GRUEN, "Gut; äußere Blätter entfernen");
		add("Eisbergsalat", Ampelfarbe.GRUEN, "Wirkstoffarm; nur kleiner Teil der Ration");
		add("Endivie", Ampelfarbe.GRUEN, "Sehr gut; ideal als Hauptfutter");
		add("Fenchel", Ampelfarbe.GRUEN, "Sehr gut; hilft bei Verdauung; nicht bei Übergewicht");
		add("Frisée Salat", Ampelfarbe.GRUEN, "Gut; Bitterstoffe ideal für Verdauung");
		add("Futterrübe", Ampelfarbe.GRUEN, "Kleine Mengen; gut für Winter lagerbar");
		add("Gelbe Beete", Ampelfarbe.GRUEN, "Gut; Oxalsäure → im Gemisch");
		add("Herbstrübe", Ampelfarbe.GRUEN, "Kann verfüttert werden");
		add("Jaromakohl", Ampelfarbe.GRUEN, "Blattreich; langsam anfüttern");
		add("Kai-Ian", Ampelfarbe.GRUEN, "Blattreicher Asiakohl; langsam anfüttern");
		add("Kapuzinerbart", Ampelfarbe.GRUEN, "Ideal, auch größere Mengen");
		add("Karotte / Möhre", Ampelfarbe.GRUEN, "Gut verträglich; nur Beikost, kein Hauptfutter");
		add("Karottengrün", Ampelfarbe.GRUEN, "Sehr artgerecht; energiereich, bei Übergewicht wenig");
		add("Knollensellerie", Ampelfarbe.GRUEN, "Gut für Winter; gut verträglich");
		add("Knollenselleriegrün", Ampelfarbe.GRUEN, "Hochwertig, große Mengen möglich");
		add("Kohlrabi", Ampelfarbe.GRUEN, "Blätter sehr beliebt; langsam anfüttern");
		add("Kohlrabiblätter", Ampelfarbe.GRUEN, "Sehr beliebt; energiereich, bei Übergewicht wenig");
		add("Kohlröschen", Ampelfarbe.GRUEN, "Rosen- × Grünkohl; langsam anfüttern");
		add("Kopfsalat", Ampelfarbe.GRUEN, "Wirkstoffarm; äußere Blätter entfernen");
		add("Lollo Rosso / Bionda", Ampelfarbe.GRUEN, "Gut; äußere Blätter entfernen");
		add("Löwenzahnsalat", Ampelfarbe.GRUEN, "Ideal als Hauptfutter; reich an Bitterstoffen");
		add("Mairübe", Ampelfarbe.GRUEN, "Grün in großen Mengen; Rübe nur Beikost");
		add("Mangold", Ampelfarbe.GRUEN, "Gut; Oxalsäure → im Gemisch; nur Blattränder");
		add("Mizuna", Ampelfarbe.GRUEN, "Seltener Blattkohl; nach Anfüttern gut");
		add("Navette", Ampelfarbe.GRUEN, "Rosa Mairübe; sehr gut");
		add("Pak Choi", Ampelfarbe.GRUEN, "Gutes Futter; mit Chinakohl verwandt");
		add("Palmkohl / Schwarzkohl", Ampelfarbe.GRUEN, "Gesund; nach Anfüttern gut; energiereich");
		add("Pastinake", Ampelfarbe.GRUEN, "Gut verträglich; Energiebombe, nicht bei Übergewicht");
		add("Petersilienwurzel", Ampelfarbe.GRUEN, "Kleine Mengen; extrem energiereich");
		add("Portulak", Ampelfarbe.GRUEN, "Ideal, auch große Mengen");
		add("Postelein / Tellerkraut", Ampelfarbe.GRUEN, "Sehr guter Wintersalat");
		add("Puntarelle", Ampelfarbe.GRUEN, "Chicorée-Art, reich an Bitterstoffen");
		add("Radicchio", Ampelfarbe.GRUEN, "Sehr gut; Bitterstoffe top für Verdauung");
		add("Radieschenblätter", Ampelfarbe.GRUEN, "Sehr beliebt, große Mengen ok");
		add("Romana", Ampelfarbe.GRUEN, "Gut; äußere Blätter entfernen");
		add("Romanesko", Ampelfarbe.GRUEN, "Blumenkohlvariante; nach Anfüttern auch mehr");
		add("Rosenkohl", Ampelfarbe.GRUEN, "Beliebt; langsam anfüttern, energiereich");
		add("Rote Beete", Ampelfarbe.GRUEN, "Energiereich; Oxalsäure → im Gemisch; Urin/Kot rot ok");
		add("Rucola", Ampelfarbe.GRUEN, "Gut; Supermarkt-Ware oft schlechter vertragen");
		add("SalaRico", Ampelfarbe.GRUEN, "Romana × Eisberg; wirkstoffarm");
		add("Sellerie", Ampelfarbe.GRUEN, "Gut; Stange blattreich, Knolle für Winter");
		add("Spinat", Ampelfarbe.GRUEN, "Beliebt; Oxalsäure → im Gemisch");
		add("Spitzkohl", Ampelfarbe.GRUEN, "Gut; langsam anfüttern");
		add("Stängelkohl", Ampelfarbe.GRUEN, "Ideal, auch größere Mengen");
		add("Stangensellerie", Ampelfarbe.GRUEN, "Blattreich, sehr beliebt, gut verträglich");
		add("Steckrübe", Ampelfarbe.GRUEN, "Gut verträglich, gut geeignet");
		add("Stielmus", Ampelfarbe.GRUEN, "Ideales Grünfutter, gut verträglich");
		add("Weißkohl", Ampelfarbe.GRUEN, "Gut; langsam anfüttern");
		add("Weiße Rübe", Ampelfarbe.GRUEN, "Kann verfüttert werden");
		add("Wirsing", Ampelfarbe.GRUEN, "Sehr gut; langsam anfüttern, große Mengen ok");
		add("Zuckerhut", Ampelfarbe.GRUEN, "Gut; Bitterstoffe super für Verdauung");
		add("Zuckermais", Ampelfarbe.GRUEN, "Nur saisonal/wenig; getrockneter Mais tabu");
		add("Zuckerrüben", Ampelfarbe.GRUEN, "Leckerli-Mengen ok");
	}

	private static void add(String name, Ampelfarbe farbe, String hinweis) {
		LISTE.add(new Gemuese(name, farbe, hinweis));
	}

	/** Gibt alle Einträge zurück. */
	public static List<Gemuese> getAlle() {
		return new ArrayList<>(LISTE);
	}

	/** Gibt alle Einträge einer bestimmten Farbe zurück. */
	public static List<Gemuese> getByFarbe(Ampelfarbe farbe) {
		List<Gemuese> result = new ArrayList<>();
		for (Gemuese g : LISTE) {
			if (g.getFarbe() == farbe)
				result.add(g);
		}
		return result;
	}

	/** Suche nach Name (case-insensitive, Teilstring). */
	public static List<Gemuese> suche(String suchbegriff) {
		List<Gemuese> result = new ArrayList<>();
		String lower = suchbegriff.toLowerCase();
		for (Gemuese g : LISTE) {
			if (g.getName().toLowerCase().contains(lower))
				result.add(g);
		}
		return result;
	}
}