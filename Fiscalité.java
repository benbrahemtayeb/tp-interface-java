public class Fiscalité {
    public static void main(String[]args){
        Personne p1=new Personne(1569872, "Bahroun", "Mohamed");
        Personne p2=new Personne(1263647, "Bjaoui", "Brahim");
        Personne p3=new Personne(1968715, "Ben Abdallah", "Karim");
        Lotissement lotissement = new Lotissement(10);
        PropriétéPrivée prop1 = new PropriétéPrivée(1, p1, "Corniche", 350, 4);
        Villa prop2 = new Villa(2, p2, "Dar Chaabane", 400, 6, true);
        Appartement prop3 = new Appartement(3, p2, "Hammamet", 1200, 8, 3);
        PropriétéProfessionnelle prop4 = new PropriétéProfessionnelle(4, p3, "Korba", 1000, 50, true);
        PropriétéProfessionnelle prop5 = new PropriétéProfessionnelle(5, p1, "Bir Bouragba", 2500, 400, false);
        lotissement.ajouter(prop1);
        lotissement.ajouter(prop2);
        lotissement.ajouter(prop3);
        lotissement.ajouter(prop4);
        lotissement.ajouter(prop5);
        lotissement.afficherProprietes();
        System.out.println("\n=== Nombre global de pièces ===");
        System.out.println("Nombre total de pièces: " + lotissement.getnbPièces());
        System.out.println("\n=== Propriété privée avec le moins d'impôts ===");
        PropriétéPrivée minImpotsProp = null;
        double minImpots = 1000000;
        for (int i = 0; i < lotissement.nombre; i++) {
            Propriété prop = lotissement.getpropriétéByIndex(i);
            if (prop instanceof PropriétéPrivée) {
                PropriétéPrivée propPrivee = (PropriétéPrivée) prop;
                double impots=propPrivee.calculImpot();
                if (impots<minImpots) {
                    minImpots=impots;
                    minImpotsProp=propPrivee;
                }
            }
        }
        if (minImpotsProp!=null) {
            System.out.println("Propriétaire: "+minImpotsProp.responsable.getNom()+" "+minImpotsProp.responsable.getPrenom());
            System.out.println("Montant des impôts: "+minImpotsProp.calculImpot()+" DT");
        }
        System.out.println("\n=== Suppression de l'appartement de Hammamet ===");
        System.out.println(lotissement.supprimer(prop3));

        LotissementPrivée lotissementPrive = new LotissementPrivée(10);
        lotissementPrive.ajouter(prop1);
        lotissementPrive.ajouter(prop2);
        System.out.println("\nPropriétés dans LotissementPrivée:");
        lotissementPrive.afficherProprietes();
        System.out.println("Nombre de pièces: "+lotissementPrive.getnbPièces());
    }  
}

