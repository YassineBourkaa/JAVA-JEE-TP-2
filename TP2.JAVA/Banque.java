public class Banque {

    private String nom;
    private CompteBancaire[] comptes;
    private int nbActuels;

    public Banque(String nom, int capaciteMax) {
        this.nom = nom;
        this.comptes = new CompteBancaire[capaciteMax];
        this.nbActuels = 0;
    }

    public void ajouterCompte(CompteBancaire c) {
        if (nbActuels >= comptes.length) {
            System.out.println("Impossible d'ajouter le compte : la banque est pleine.");
        } else {
            comptes[nbActuels] = c;
            nbActuels++;
            System.out.println("Compte n°" + c.getNumero() + " (" + c.getTitulaire() + ") ajouté avec succès.");
        }
    }

    public void afficherTous() {
        System.out.printf( "  Banque : %-31s%n", nom);
        System.out.printf( "  Comptes enregistrés : %-18d%n", nbActuels);
        if (nbActuels == 0) {
            System.out.println("Aucun compte enregistré.");
            return;
        }

        for (int i = 0; i < nbActuels; i++) {
            comptes[i].afficher();
        }
    }

    public static void main(String[] args) {
        Banque banque = new Banque("Al Maghrib Bank", 3);
        CompteBancaire c1 = new CompteBancaire("Alice Dupont",  1000.0, 500.0);
        CompteBancaire c2 = new CompteBancaire("Bob Martin",     800.0, 200.0);
        CompteBancaire c3 = new CompteBancaire("Clara Benali",  1500.0, 300.0);
        CompteBancaire c4 = new CompteBancaire("David Ould",     600.0, 100.0);

        System.out.println("=== Ajout des comptes ===\n");
        banque.ajouterCompte(c1);
        banque.ajouterCompte(c2);
        banque.ajouterCompte(c3);
        banque.ajouterCompte(c4); // dépasse la capacité → message d'erreur

        System.out.println("\n=== Affichage de tous les comptes ===\n");
        banque.afficherTous();
    }
}