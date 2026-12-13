package mastermind.modele;

import java.util.Random;

/** Tests des jalons 1 à 4 (à lancer avec Run File). */
public class Verification {

    private static void eval(String s, String p) {
        Resultat r = Evaluateur.evaluer(new Combinaison(s), new Combinaison(p));
        System.out.println(s + " / " + p + " -> " + r.getBienPlaces() + " BP, " + r.getMalPlaces() + " MP");
    }

    public static void main(String[] args) {
        System.out.println("--- Jalon 1 ---");
        System.out.println(Combinaison.COULEURS.charAt(0) + ", " + Combinaison.COULEURS.charAt(5) + ", "
                + Combinaison.COULEURS.indexOf('B') + ", " + Combinaison.COULEURS.indexOf('M') + ", "
                + Combinaison.COULEURS.indexOf('X'));
        for (String s : new String[]{"r b r v", "RRRR", "RBR", "RBRVX", "R ?RV", ""}) {
            System.out.println("estValide(\"" + s + "\") = " + Combinaison.estValide(s));
        }
        Combinaison c = new Combinaison(Combinaison.normaliser("r b r v"));
        System.out.println(c.couleurA(0) + " " + c.couleurA(1) + " " + c.couleurA(2) + " " + c.couleurA(3));
        Combinaison t1 = Combinaison.tirer(new Random(12));
        Combinaison t2 = Combinaison.tirer(new Random(12));
        System.out.println(t1.getCode().equals(t2.getCode()) + " / " + Combinaison.estValide(t1.getCode()));

        System.out.println("--- Jalon 2 (régression) ---");
        eval("RBRV", "RBRV");  // 4 0
        eval("RBRV", "JJOO");  // 0 0
        eval("RBRV", "RRRR");  // 2 0
        eval("RBRV", "BRRR");  // 1 2
        eval("RBRV", "BRVR");  // 0 4
        eval("RBVJ", "BBOO");  // 1 0
        eval("RRBB", "BBRR");  // 0 4
        eval("RRRR", "RBBB");  // 1 0
        eval("RBVJ", "RBVM");  // 3 0
        eval("RBVJ", "OBOO");  // 1 0
        eval("RBRV", "BRRR");  // enchaînement : 1 2, 0 0, 1 2
        eval("RBRV", "JJOO");
        eval("RBRV", "BRRR");

        System.out.println("--- Jalon 4 ---");
        Partie p = new Partie(new Combinaison("RBRV"));
        System.out.println(p.getSecretRevele());
        System.out.println(p.proposer("XYZ") + " / " + p.getNombreEssais());
        System.out.println(p.proposer("b r r r") + " / " + p.getNombreEssais() + " / "
                + p.getEssai(0).getProposition().getCode() + " "
                + p.getEssai(0).getResultat().getBienPlaces() + " "
                + p.getEssai(0).getResultat().getMalPlaces());

        Partie g = new Partie(new Combinaison("RBRV"));
        for (int i = 0; i < 9; i++) g.proposer("JJOO");
        g.proposer("RBRV");
        System.out.println(g.getEtat() + " / " + g.getNombreEssais() + " / " + g.getSecretRevele()
                + " / encore JJOO : " + g.proposer("JJOO") + " / " + g.getNombreEssais());

        Partie d = new Partie(new Combinaison("RBRV"));
        for (int i = 0; i < 10; i++) d.proposer("JJOO");
        System.out.println(d.getEtat() + " / " + d.getNombreEssais() + " / " + d.getSecretRevele());
    }
}
