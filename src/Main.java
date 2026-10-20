public class Main {
    public static void main(String[] args) {
        int initialAmount = 100;
        int replenishmentAmount = 1999;
        int bonusAmount;
        if (replenishmentAmount > 1000) {
            bonusAmount = replenishmentAmount / 100;
        } else {
            bonusAmount = 0;
        }
        int totalAmount = (initialAmount + replenishmentAmount + bonusAmount);
        System.out.println(bonusAmount);
        System.out.println(totalAmount);

    }
}