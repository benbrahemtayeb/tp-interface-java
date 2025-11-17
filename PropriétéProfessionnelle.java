public class PropriétéProfessionnelle extends Propriété{
    private int nbEmployes;
    private boolean estEtatique;
    public PropriétéProfessionnelle(int i,Personne p,String a,double s,int nb,boolean est){
        super(i,p,a,s);
        nbEmployes=nb;
        estEtatique=est;
    }
    public String toString(){return super.toString()+" Nombre Emp: "+nbEmployes+" Etatique: "+estEtatique;}
    public double calculImpot(){
        if(estEtatique){
            return 0;
        }
        else{
            return 100*(surface/100)+30*nbEmployes;
        }
    }
}
