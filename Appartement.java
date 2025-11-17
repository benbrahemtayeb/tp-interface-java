public class Appartement extends PropriétéPrivée{
    private int numEtage;
    public Appartement(int i,Personne p,String a,double s,int nb,int e){
        super(i,p,a,s,nb);
        numEtage=e;
    }
    public String toString(){return super.toString()+" Num Etage: "+numEtage;}
}
