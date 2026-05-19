package gojo;

/**
 * Interface für den Datenbankzugriff.
 * Gibt die nächste geplante Portion zurück.
 * Gibt null zurück, solange keine Daten vorhanden sind.
 */
public interface FutterplanService {
    Portion getNaechstePortion();
}