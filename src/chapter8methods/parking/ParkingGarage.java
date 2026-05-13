package chapter8methods.parking;

public class ParkingGarage {

    public double calculateCharges(double ore) {

        double taxa = 2.0;

        if (ore > 3) {
            taxa += Math.ceil(ore - 3) * 0.5;
        }

        if (taxa > 10) {
            taxa = 10;
        }

        return taxa;
    }
}