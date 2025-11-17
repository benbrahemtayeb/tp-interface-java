public class PropriétéPrivée extends Propriété{
    private int nbPieces;
    public PropriétéPrivée(int i,Personne p,String a,double s,int nb){
        super(i,p,a,s);
        nbPieces=nb;
    }
    public String toString(){return super.toString()+" Nombre de pieces: "+nbPieces;}
    public double calculImpot(){
        return 50*(surface/100)+10*nbPieces;
    }
    public int getnbPièces(){
        return nbPieces;
    }
    
}
