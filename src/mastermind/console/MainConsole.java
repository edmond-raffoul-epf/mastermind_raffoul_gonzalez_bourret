package mastermind.console;

import java.util.Random;
import java.util.Scanner;
import mastermind.modele.Combinaison;
import mastermind.modele.Essai;
import mastermind.modele.Partie;

public class MainConsole {

    /** Une ligne du tableau ; essai == null pour une ligne disponible. */
    static void afficherLigne(int numero, Essai essai) {
        StringBuilder prop = new StringBuilder();
        String bp = "-";
        String mp = "-";
        
        for (int i = 0; i < 4; i++) {
            prop.append(essai == null ? "." : essai.getProposition().couleurA(i));
            if (i < 3) prop.append(' ');
        }
        if (essai != null) {
            bp = String.valueOf(essai.getResultat().getBienPlaces());
            mp = String.valueOf(essai.getResultat().getMalPlaces());
        }
        System.out.printf("%-6d %-12s %-3s %-3s%n", numero, prop, bp, mp);
    }

    public static void afficherPlateau(Partie partie) {
        System.out.printf("%-6s %-12s %-3s %-3s%n", "Essai", "Proposition", "BP", "MP");
        for (int i = 0; i < Partie.MAX_ESSAIS; i++) {
            afficherLigne(i + 1, i < partie.getNombreEssais() ? partie.getEssai(i) : null);
        }
    }

    private static boolean estDemo(String[] args) {
        if (args.length == 0) return false;
        String a = args[0];
        return a.equals("-demo") || a.equals("--demo") || a.equals("\u2013demo");
    }

    public static void main(String[] args) {
        Combinaison secret = estDemo(args) ? new Combinaison("RBRV")
                : Combinaison.tirer(new Random());
        Partie partie = new Partie(secret);
        Scanner clavier = new Scanner(System.in);

        while (true) {
            System.out.println();
            afficherPlateau(partie);
            System.out.println("Essais utilisés : " + partie.getNombreEssais() + " / " + Partie.MAX_ESSAIS);

            if (partie.estTerminee()) {
                if ("gagnee".equals(partie.getEtat())) {
                    System.out.println("Victoire en " + partie.getNombreEssais() + " essai(s) !");
                } else {
                    System.out.println("Perdu : les " + Partie.MAX_ESSAIS + " essais sont épuisés.");
                }
                System.out.println("Secret : " + partie.getSecretRevele());
                break;
            }

            System.out.println("Couleurs : R B V J O M");
            System.out.print("Entrez quatre couleurs : ");
            if (!clavier.hasNextLine()) {      // entrée fermée : on s'arrête proprement
                System.out.println();
                break;
            }
            String saisie = clavier.nextLine();
            if (!partie.proposer(saisie)) {
                System.out.println("Entrez quatre couleurs parmi R, B, V, J, O, M");
            }
        }
        clavier.close();
    }
}
