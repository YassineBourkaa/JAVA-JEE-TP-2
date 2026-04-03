public class TestBanque {

    public static void main(String[] args) {
        Banque marocBank = new Banque("MarocBank", 1500);
        CompteBancaire c1 = new CompteBancaire("Youssef Alami",  2000.0, 500.0);
        CompteBancaire c2 = new CompteBancaire("Fatima Zahra",   1500.0, 300.0);
        CompteBancaire c3 = new CompteBancaire("Karim Bennani",   800.0, 200.0);

        System.out.println("          AJOUT DES COMPTES             ");
        marocBank.ajouterCompte(c1);
        marocBank.ajouterCompte(c2);
        marocBank.ajouterCompte(c3);
        System.out.println(" OPÉRATIONS SUR C1 (Youssef)    ");
        c1.deposer(500.0);   
        c1.deposer(-100.0);     
        c1.retirer(800.0);         
        c1.retirer(3000.0);      

        System.out.println("VIREMENT DE C2 (Fatima) VERS C3");
        c2.virementVers(c3, 400.0);
        c2.virementVers(c3, 5000.0); 

        System.out.println(" ÉTAT DE TOUS LES COMPTES");
        marocBank.afficherTous();
        System.out.println("CALCUL DES INTÉRÊTS SUR C2");
        System.out.printf("Solde actuel de c2              : %.2f MAD%n", c2.getSolde());
        System.out.printf("Avec taux standard (%.0f%%)       : %.2f MAD%n",
                CompteBancaire.getTauxInteretAnnuel() * 100,
                c2.calculerSoldeAvecInterets());
        System.out.printf("Avec taux + bonus 1.5%%          : %.2f MAD%n",
                c2.calculerSoldeAvecInterets(0.015));
        System.out.println("STATISTIQUES GLOBALES ");

        System.out.println("Nombre total de comptes créés   : " + CompteBancaire.getNbComptes());
        System.out.printf("Taux d'intérêt annuel courant",
                CompteBancaire.getTauxInteretAnnuel() * 100);
    }
}