package chapter8methods.restaurant;

public class RestaurantSystem {

    String[] produse = {"Pizza", "Burger", "Cola"};
    double[] preturi = {120, 80, 30};

    public void afiseazaMeniu() {

        for (int i = 0; i < produse.length; i++) {
            System.out.println((i + 1) + ". " + produse[i] + " - " + preturi[i]);
        }
    }

    public double calculeazaTotal(int produs, int cantitate) {
        return preturi[produs] * cantitate;
    }
}