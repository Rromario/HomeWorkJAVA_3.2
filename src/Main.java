public class Main {
    public static void main(String[] args) {
        int initial_amount;
        initial_amount = 100;
        int replenishment_amount;
        replenishment_amount = 1999;
        int bonus_amount;
        if (replenishment_amount > 1000) {
            bonus_amount = replenishment_amount / 100;
        } else {
            bonus_amount = 0;
        }
        int total_amount;
        total_amount = (initial_amount + replenishment_amount + bonus_amount);
        System.out.println(bonus_amount);
        System.out.println(total_amount);

    }
}