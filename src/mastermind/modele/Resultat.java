package mastermind.modele;

/** Les deux compteurs d'une évaluation. Immuable. */
public class Resultat {

    private final int bienPlaces;
    private final int malPlaces;

    public Resultat(int bienPlaces, int malPlaces) {
        this.bienPlaces = bienPlaces;
        this.malPlaces = malPlaces;
    }

    public int getBienPlaces() {
        return bienPlaces;
    }

    public int getMalPlaces() {
        return malPlaces;
    }
}
