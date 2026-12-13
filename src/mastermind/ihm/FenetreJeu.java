package mastermind.ihm;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import javax.swing.*;
import mastermind.modele.*;

/**
 * Fenêtre du jeu. Les composants de initComponents() sont créés à la main
 * (mêmes noms que dans le sujet) : le projet compile sans le Designer NetBeans.
 */
public class FenetreJeu extends JFrame {

    private final boolean demonstration;
    private Partie partie;
    private final StringBuilder brouillon = new StringBuilder();
    private final LigneGraphique[] lignes = new LigneGraphique[Partie.MAX_ESSAIS];
    private final PionGraphique[] apercu = new PionGraphique[4];
    private final JButton[] boutonsCouleur = new JButton[Combinaison.COULEURS.length()];

    // composants "du Designer"
    private JPanel zonePlateau;
    private JPanel zoneCouleurs;
    private JPanel zoneBrouillon;
    private JLabel lblEtat;
    private JLabel lblSecret;
    private JButton btnRetirer;
    private JButton btnValider;
    private JButton btnRejouer;

    public FenetreJeu() {
        this(false);
    }

    public FenetreJeu(boolean demonstration) {
        this.demonstration = demonstration;
        initComponents();
        construireComposants();
        nouvellePartie();
        pack();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("Mastermind");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 0));

        zonePlateau = new JPanel();
        zonePlateau.setPreferredSize(new Dimension(470, 450));
        add(zonePlateau, BorderLayout.WEST);

        JPanel droite = new JPanel();
        droite.setLayout(new BoxLayout(droite, BoxLayout.Y_AXIS));
        droite.setPreferredSize(new Dimension(290, 450));

        lblEtat = new JLabel("Essai 1 sur 10");
        lblSecret = new JLabel("Secret : ? ? ? ?");
        zoneCouleurs = new JPanel();
        zoneCouleurs.setMaximumSize(new Dimension(280, 80));
        zoneBrouillon = new JPanel();
        zoneBrouillon.setMaximumSize(new Dimension(280, 40));
        btnRetirer = new JButton("Retirer le dernier");
        btnValider = new JButton("Valider");
        btnRejouer = new JButton("Rejouer");

        droite.add(lblEtat);
        droite.add(lblSecret);
        droite.add(Box.createVerticalStrut(15));
        droite.add(new JLabel("Couleurs"));
        droite.add(zoneCouleurs);
        droite.add(Box.createVerticalStrut(15));
        droite.add(new JLabel("Proposition en préparation"));
        droite.add(zoneBrouillon);
        droite.add(Box.createVerticalStrut(15));
        droite.add(btnRetirer);
        droite.add(btnValider);
        droite.add(btnRejouer);
        add(droite, BorderLayout.CENTER);

        btnRetirer.addActionListener(e -> retirer());
        btnValider.addActionListener(e -> valider());
        btnRejouer.addActionListener(e -> nouvellePartie());
    }

    private void construireComposants() {
        zonePlateau.setLayout(new GridLayout(lignes.length + 1, 1, 0, 3));
        JPanel entete = new JPanel(new GridLayout(1, 7, 4, 0));
        for (String titre : new String[]{"Essai", "P1", "P2", "P3", "P4", "BP", "MP"})
            entete.add(new JLabel(titre, SwingConstants.CENTER));
        zonePlateau.add(entete);
        for (int i = 0; i < lignes.length; i++) {
            lignes[i] = new LigneGraphique(i + 1);
            zonePlateau.add(lignes[i]);
        }

        zoneBrouillon.setLayout(new GridLayout(1, 4, 3, 0));
        for (int i = 0; i < apercu.length; i++) {
            apercu[i] = new PionGraphique();
            zoneBrouillon.add(apercu[i]);
        }

        zoneCouleurs.setLayout(new GridLayout(2, 3, 3, 3));
        for (int i = 0; i < boutonsCouleur.length; i++) {
            final String code = String.valueOf(Combinaison.COULEURS.charAt(i));
            JButton bouton = new JButton(code);
            bouton.setBackground(PionGraphique.fond(code));
            bouton.setForeground(PionGraphique.encre(code));
            bouton.setOpaque(true);
            bouton.addActionListener(e -> ajouter(code));
            boutonsCouleur[i] = bouton;
            zoneCouleurs.add(bouton);
        }
    }

    private void actualiser() {
        int n = partie.getNombreEssais();
        boolean fini = partie.estTerminee();
        for (int i = 0; i < lignes.length; i++) {
            lignes[i].afficher(i < n ? partie.getEssai(i) : null);
        }
        for (int i = 0; i < apercu.length; i++) {
            String code = i < brouillon.length() ? brouillon.substring(i, i + 1) : "";
            apercu[i].afficher(code);
        }
        for (JButton bouton : boutonsCouleur)
            bouton.setEnabled(!fini && brouillon.length() < 4);
        btnRetirer.setEnabled(!fini && brouillon.length() > 0);
        btnValider.setEnabled(!fini && brouillon.length() == 4);
        btnRejouer.setEnabled(fini);

        lblSecret.setText("Secret : " + partie.getSecretRevele());
        if (!fini)
            lblEtat.setText("Essai " + (n + 1) + " sur " + Partie.MAX_ESSAIS);
        else if ("gagnee".equals(partie.getEtat()))
            lblEtat.setText("Victoire en " + n + " essai(s)");
        else
            lblEtat.setText("Perdu en " + n + " essais");
    }

    private void ajouter(String code) {
        if (partie.estTerminee() || brouillon.length() >= 4) return;
        brouillon.append(code);
        actualiser();
    }

    private void retirer() {
        if (partie.estTerminee() || brouillon.length() == 0) return;
        brouillon.deleteCharAt(brouillon.length() - 1);
        actualiser();
    }

    private void valider() {
        if (partie.proposer(brouillon.toString())) brouillon.setLength(0);
        actualiser();
    }

    private void nouvellePartie() {
        Combinaison secret = demonstration ? new Combinaison("RBRV")
                : Combinaison.tirer(new java.util.Random());
        partie = new Partie(secret);
        brouillon.setLength(0);
        actualiser();
    }
}
