public class Villa extends PropriétéPrivée{
    private boolean avecPiscine;
    public Villa(int i,Personne p,String a,double s,int nb,boolean P){
        super(i,p,a,s,nb);
        avecPiscine=P;
    }
    public String toString(){return super.toString()+" Piscine: "+avecPiscine;}
    public double calculImpot(){
        if(avecPiscine){
            return super.calculImpot()+200;
        }
        else{
            return super.calculImpot();
        }
    }

}   
