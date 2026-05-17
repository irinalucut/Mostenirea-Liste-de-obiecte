import java.util.ArrayList;
public class Depozit {
    private ArrayList<Produs> produse = new ArrayList<>();
    public void adaugareProdus(Produs p){
        for ( int i = 0; i < produse.size(); i++){
            if (produse.get(i).getCod() == p.getCod()){
                int cantitateVeche = produse.get(i).getCantitate();
            produse.get(i).setCantitate(cantitateVeche + 1);
                return;
            }
        }
        p.setCantitate(1);
        produse.add(p);
    }
     public void afiseaza() {
        for (Produs p : produse) {
            System.out.println(
                p.getNume() + " | cantitate: " + p.getCantitate() +
                " | pret: " + p.calculPret()
            );
        }
    }
    
}
