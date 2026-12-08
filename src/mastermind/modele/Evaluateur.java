package mastermind.modele;

/** Calcul des bien placés (BP) et mal placés (MP). Aucun état conservé. */
public class Evaluateur {

    public static Resultat evaluer(Combinaison secret, Combinaison proposition) {
        // Variables locales : recréées (donc remises à zéro) à chaque appel.
        int bienPlaces = 0;
        int malPlaces = 0;
        int[] resteSecret = new int[Combinaison.COULEURS.length()];
        int[] resteProposition = new int[Combinaison.COULEURS.length()];

        // Passage 1 : les positions exactes ; on compte le reste couleur par couleur.
        for (int i = 0; i < 4; i++) {
            String s = secret.couleurA(i);
            String p = proposition.couleurA(i);
            if (s.equals(p)) {
                bienPlaces++;
            } else {
                resteSecret[Combinaison.COULEURS.indexOf(s)]++;
                resteProposition[Combinaison.COULEURS.indexOf(p)]++;
            }
        }

        // Passage 2 : pour chaque couleur, nombre de paires = minimum des deux quantités.
        for (int c = 0; c < resteSecret.length; c++) {
            malPlaces += Math.min(resteSecret[c], resteProposition[c]);
        }
        return new Resultat(bienPlaces, malPlaces);
    }
}
