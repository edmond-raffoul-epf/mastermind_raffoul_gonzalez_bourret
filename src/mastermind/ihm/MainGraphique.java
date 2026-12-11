package mastermind.ihm;

public class MainGraphique {}

    public static void main(String[] args) {
        boolean demo = args.length > 0
                && ("-demo".equals(args[0]) || "--demo".equals(args[0]) || "\u2013demo".equals(args[0]));
        javax.swing.SwingUtilities.invokeLater(
                () -> new FenetreJeu(demo).setVisible(true));
    }
}
