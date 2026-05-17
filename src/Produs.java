abstract class Produs {
    private int cod;
    private String nume;
    private int pretBaza;
    private int cantitate;
    public abstract double calculPret();

    public Produs(int cod, String nume, int pretBaza, int cantitate){
        this.cod = cod;
        this.nume = nume;
        this.pretBaza = pretBaza;
        this.cantitate = cantitate;
    }
    public int getPretBaza(){
        return pretBaza;
    }
    public int getCantitate(){
        return cantitate;
    }
    public int getCod(){
        return cod;
    }
    public String getNume(){
        return nume;
    }
    public void setCantitate(int cantitate){
        this.cantitate = cantitate;
    }

    public void adaugareProdus(){
        if (cantitate == 0){
            cantitate++;
        }

    }

}
