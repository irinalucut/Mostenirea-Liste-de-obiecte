public class App {
    public static void main(String[] args) throws Exception {
     Depozit d = new Depozit();

        Produs p1 = new Necompensat(1, "Mere", 10, 0);
        Produs p2 = new Compensat(2, "Pere", 20, 0, 0.7);

        d.adaugareProdus(p1);
        d.adaugareProdus(p2);
        d.adaugareProdus(p1); // încă un măr

        d.afiseaza();
    }
}
