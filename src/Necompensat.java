public class Necompensat extends Produs {

    public Necompensat(int cod, String nume, int pretBaza, int cantitate){
        super(cod, nume, pretBaza, cantitate);
    }
    public  double calculPret(){
        return getPretBaza();
    }

    
}