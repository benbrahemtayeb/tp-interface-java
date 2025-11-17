public class Personne{
   private int cin;
   private String nom;
   private String prenom;
   public Personne(int cin,String nom,String prenom){
    this.cin=cin;
    this.nom=nom;
    this.prenom=prenom;
   }
   public void setCin(int c){cin=c;}
   public int getCin(){return cin;}
   public void setNom(String nom){this.nom=nom;}
   public String getNom(){return nom;}
   public void setPrenom(String pren){prenom=pren;}
   public String getPrenom(){return prenom;}
   public String toString(){return "Nom: "+nom+" Prenom: "+prenom+" CIN:"+cin;}
   
}