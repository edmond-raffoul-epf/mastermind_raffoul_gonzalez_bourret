package mastermind.modele;

import java.util.Random;

/** Quatre pions ordonnés. Valeur immuable : attributs private final. */
public class Combinaison {

    public static final String COULEURS = "RBVJOM";

    private final String code;

    /** Précondition : quatre codes déjà normalisés et valides. */
    public Combinaison(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    public String couleurA(int position) {
        return String.valueOf(code.charAt(position));
    }

    /** Supprime les espaces, met en majuscules ; null devient "". */
    public static String normaliser(String saisie) {
        if (saisie == null) {
            return "";
        }
        return saisie.replace(" ", "").toUpperCase();
    }

    /** Vrai si la saisie normalisée fait 4 lettres, toutes dans COULEURS. */
    public static boolean estValide(String saisie) {
        String s = normaliser(saisie);
        if (s.length() != 4) {          // on vérifie la longueur AVANT de lire les lettres
            return false;
        }
        for (int i = 0; i < 4; i++) {
            if (COULEURS.indexOf(s.charAt(i)) == -1) {
                return false;
            }
        }
        return true;
    }

    /** Quatre tirages indépendants avec le générateur reçu. */
    public static Combinaison tirer(Random hasard) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 4; i++) {
            sb.append(COULEURS.charAt(hasard.nextInt(COULEURS.length())));
        }
        return new Combinaison(sb.toString());
    }
}
