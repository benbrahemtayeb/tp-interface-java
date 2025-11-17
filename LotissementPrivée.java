public class LotissementPrivée extends Lotissement{
    public LotissementPrivée(int capacité) {
        super(capacité);
    }
    public boolean ajouter(Propriété p) {
        if (p instanceof PropriétéPrivée && nombre<tabProp.length) {
            tabProp[nombre] = p;
            nombre++;
            return true;
        }
        return false;
    }
    public PropriétéPrivée getpropriétéByIndex(int i) {
        if (i>=0 && i<nombre) {
            return (PropriétéPrivée) tabProp[i];
        }
        return null;
    }
    public int getnbPièces() {
        int total=0;
        for (int i=0;i<nombre;i++) {
            PropriétéPrivée prop=(PropriétéPrivée) tabProp[i];
            total+=prop.getnbPièces();
        }
        return total;
    }
}

