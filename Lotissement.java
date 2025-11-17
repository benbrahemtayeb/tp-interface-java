public class Lotissement implements GestionPropriete{
    protected Propriété[] tabProp;
    protected int nombre;
    protected int capacité;
    public Lotissement(int capacité){
        this.capacité=capacité;
        tabProp=new Propriété[capacité];
    }
    public void afficherProprietes(){
        System.out.println("=============Propriétés:=============\n");
        for(int i=0;i<nombre;i++){
            System.out.println(tabProp[i].toString()+"\n");
        }
    }
    public boolean ajouter(Propriété p){
        if(nombre<capacité){
            tabProp[nombre]=p;
            nombre++;
            return true;
        }
        else{
            return false;
        }
    }
    public boolean supprimer(Propriété p){
        for(int i=0;i<nombre;i++){
            if(tabProp[i].id==p.id){
                for(int j=i;j<nombre-1;j++){
                    tabProp[j]=tabProp[j+1];
                }
                tabProp[nombre]=null;
                nombre--;
                return true;
            }
        }
        return false;
    }
    public Propriété getpropriétéByIndex(int i){
        for(int j=0;j<nombre;j++){
            if(j==i){
                return tabProp[j];
            }
        }
        return null;
    }
    public int getnbPièces(){
        int s=0;
        for(int i=0;i<nombre;i++){
            if(tabProp[i] instanceof PropriétéPrivée){
                s++;
            }
        }
        return s;
    }
}
