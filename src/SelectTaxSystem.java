public class SelectTaxSystem {

    public static int taxEarningsMinusSpendings(int earnings, int spendings) {
        int tax = (earnings - spendings) * 15 / 100;
        if (tax >= 0) {
            return tax;
        } else {
            return 0;
        }
    }

    public static int taxEarnings(int earnings) {
        int taxEarning = earnings * 6 / 100;
        if (taxEarning >= 0) {
            return taxEarning;
        } else {
            return 0;
        }

    }
}