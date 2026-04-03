public class CompteBancaire {

    private static int nbComptes = 0;
    private static double tauxInteretAnnuel = 0.03;

    private int numero;
    private String titulaire;
    private double solde;
    private double decouvertAutorise;

    public CompteBancaire() {
        nbComptes++;
        this.numero = nbComptes;
        this.titulaire = "Inconnu";
        this.solde = 0.0;
        this.decouvertAutorise = 0.0;
    }
    public CompteBancaire(String titulaire, double soldeInitial, double decouvertAutorise) {
        nbComptes++;
        this.numero = nbComptes;
        setTitulaire(titulaire);
        this.solde = soldeInitial;
        setDecouvertAutorise(decouvertAutorise);
    }
    public int getNumero() {
        return numero;
    }

    public String getTitulaire() {
        return titulaire;
    }

    public void setTitulaire(String titulaire) {
        if (titulaire == null || titulaire.trim().isEmpty()) {
            System.out.println("Erreur : le nom du titulaire ne peut pas être vide.");
        } else {
            this.titulaire = titulaire;
        }
    }

    public double getSolde() {
        return solde;
    }

    public double getDecouvertAutorise() {
        return decouvertAutorise;
    }

    public void setDecouvertAutorise(double decouvertAutorise) {
        if (decouvertAutorise < 0) {
            System.out.println("Erreur : le découvert autorisé ne peut pas être négatif.");
        } else {
            this.decouvertAutorise = decouvertAutorise;
        }
    }
    public static int getNbComptes() {
        return nbComptes;
    }

    public static double getTauxInteretAnnuel() {
        return tauxInteretAnnuel;
    }

    public static void setTauxInteretAnnuel(double taux) {
        if (taux < 0) {
            System.out.println("Erreur : le taux d'intérêt ne peut pas être négatif.");
        } else {
            tauxInteretAnnuel = taux;
        }
    }
    public void afficher() {
        System.out.printf( " Compte n°      : %-24d%n", numero);
        System.out.printf( " Titulaire      : %-24s%n", titulaire);
        System.out.printf( " Solde          : %-20.2f MAD %n", solde);
        System.out.printf( " Découvert auto.: %-20.2f MAD %n", decouvertAutorise);
    }
    public void deposer(double montant) {
        if (montant <= 0) {
            System.out.println("Montant de dépôt invalide.");
        } else {
            solde += montant;
            System.out.printf("Dépôt de %.2f MAD effectué. Nouveau solde : %.2f MAD%n", montant, solde);
        }
    }
    public void retirer(double montant) {
        if (montant <= 0 || montant > solde + decouvertAutorise) {
            System.out.println("Retrait refusé.");
        } else {
            solde -= montant;
            System.out.printf("Retrait de %.2f MAD effectué. Nouveau solde : %.2f MAD%n", montant, solde);
        }
    }
    public void virementVers(CompteBancaire autre, double montant) {
        if (montant <= 0 || montant > solde + decouvertAutorise) {
            System.out.println("Virement impossible : montant ou solde insuffisant.");
        } else {
            solde -= montant;
            autre.solde += montant;
            System.out.printf("Virement de %.2f MAD vers le compte n°%d effectué.%n", montant, autre.getNumero());
        }
    }
    public double calculerSoldeAvecInterets() {
        return solde * (1 + tauxInteretAnnuel);
    }
    public double calculerSoldeAvecInterets(double bonus) {
        return solde * (1 + tauxInteretAnnuel + bonus);
    }
    public static void main(String[] args) {
        System.out.println("=== Création des comptes ===\n");
        CompteBancaire c1 = new CompteBancaire("Alice Dupont", 1000.0, 500.0);
        CompteBancaire c2 = new CompteBancaire("Bob Martin",  800.0, 200.0);
        CompteBancaire c3 = new CompteBancaire(); // constructeur par défaut
        c1.afficher();
        c2.afficher();
        c3.afficher();
        System.out.println("Nombre total de comptes : " + CompteBancaire.getNbComptes());
        System.out.println();
        System.out.println("=== Dépôts ===");
        c1.deposer(200.0);
        c1.deposer(-50.0);   // invalide
        System.out.println();
        System.out.println("=== Retraits (solde=1200, découvert=500) ===");
        c1.retirer(1200.0);  // Autorisé : 1200 ≤ 1200+500
        c1.retirer(1600.0);  // Refusé   : 1600 > 0+500
        System.out.println();
        System.out.println("=== Virement ===");
        CompteBancaire cA = new CompteBancaire("Emetteur",     1000.0, 500.0);
        CompteBancaire cB = new CompteBancaire("Destinataire",  200.0, 100.0);
        cA.virementVers(cB, 400.0);
        cA.afficher();
        cB.afficher();
        System.out.println();
        System.out.println("=== Intérêts ===");
        System.out.printf("Taux annuel : %.0f%%%n", CompteBancaire.getTauxInteretAnnuel() * 100);
        System.out.printf("Solde actuel c2         : %.2f MAD%n", c2.getSolde());
        System.out.printf("Avec taux standard (3%%) : %.2f MAD%n", c2.calculerSoldeAvecInterets());
        System.out.printf("Avec bonus +1%%           : %.2f MAD%n", c2.calculerSoldeAvecInterets(0.01));
        System.out.println();
        CompteBancaire.setTauxInteretAnnuel(0.05);
        System.out.printf("Nouveau taux global : %.0f%%%n", CompteBancaire.getTauxInteretAnnuel() * 100);
        System.out.printf("Solde c2 avec nouveau taux : %.2f MAD%n", c2.calculerSoldeAvecInterets());
    }
}