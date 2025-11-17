public abstract class Propriété {
    protected int id;
    protected Personne responsable;
    protected String adresse;
    protected double surface;
    public Propriété(int i,Personne p,String a,double s){
        id=i;
        responsable=p;
        adresse=a;
        surface=s;
    }
    public String toString(){return "ID: "+id+" Responsable: "+responsable.toString()+" Adresse: "+adresse+" Surface: "+surface;}
    public abstract double calculImpot();
}
