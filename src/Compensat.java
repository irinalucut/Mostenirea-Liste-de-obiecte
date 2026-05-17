public class Compensat extends Produs{
    private double coeficient;

    public Compensat(int cod, String nume, int pretBaza, int cantitate, double coeficient){
        super(cod, nume, pretBaza, cantitate);
        this.coeficient = coeficient;

    }
    public double getCoeficient(){
        return coeficient;
    }

    public  double calculPret(){
        return getPretBaza() * coeficient;
    }
    
}
