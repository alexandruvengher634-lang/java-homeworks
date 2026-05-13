package accessmodifiers;

public class Main {
    public static void main(String[] args) {

        SavingsAccount saver1 = new SavingsAccount(2000);
        SavingsAccount saver2 = new SavingsAccount(3000);

        SavingsAccount.modificaRataDobanzii(0.04);

        saver1.calculeazaDobandaLunara();
        saver2.calculeazaDobandaLunara();

        System.out.println(saver1.getSold());
        System.out.println(saver2.getSold());

        SavingsAccount.modificaRataDobanzii(0.05);

        saver1.calculeazaDobandaLunara();
        saver2.calculeazaDobandaLunara();

        System.out.println(saver1.getSold());
        System.out.println(saver2.getSold());
    }
}