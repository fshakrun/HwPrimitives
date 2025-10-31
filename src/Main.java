import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int earnings = 0;
        int spendings = 0;

        while (true) {
            System.out.println("\nВыберите операцию и введите её номер: ");
            System.out.println("1. Добавить новый доход: ");
            System.out.println("2. Добавить новый расход: ");
            System.out.println("3. Выбрать систему налогообложения: ");
            System.out.println("Для выхода введите: end");

            String input = scanner.nextLine();

            if ("end".equalsIgnoreCase(input)) {
                System.out.println("Программа завершена!");
                break;
            }

            int operation = Integer.parseInt(input);

            switch (operation) {
                case 1:
                    System.out.println("Введите сумму дохода: ");
                    String moneyStr = scanner.nextLine();
                    int money = Integer.parseInt(moneyStr);
                    earnings += money;
                    break;
                case 2:
                    System.out.println("Введите сумму расходов: ");
                    String spendingStr = scanner.nextLine();
                    int spendingEntry = Integer.parseInt(spendingStr);
                    spendings += spendingEntry;
                    break;
                case 3:
                    int taxEarnings = SelectTaxSystem.taxEarnings(earnings);
                    int taxEarningsMinusSpendings = SelectTaxSystem.taxEarningsMinusSpendings(earnings, spendings);

                    if (taxEarnings < taxEarningsMinusSpendings) {
                        System.out.println("\nМы советуем вам УСН доходы");
                        System.out.println("Ваш налог составит: " + taxEarnings + " рублей");
                        System.out.println("Налог на другой системе: " + taxEarningsMinusSpendings + " рублей");
                        System.out.println("Экономия: " + (taxEarningsMinusSpendings - taxEarnings) + " рублей");
                    } else if (taxEarnings > taxEarningsMinusSpendings) {
                        System.out.println("\nМы советуем вам УСН доходы минус расходы");
                        System.out.println("Ваш налог составит: " + taxEarningsMinusSpendings + " рублей");
                        System.out.println("Налог на другой системе: " + taxEarnings + " рублей");
                        System.out.println("Экономия: " + (taxEarnings - taxEarningsMinusSpendings) + " рублей");
                    } else {
                        System.out.println("\nМожете выбрать любую систему налогообложения — налоги одинаковы!");
                        System.out.println("Налог составит: " + taxEarnings + " рублей");
                    }
                    break;
                default:
                    System.out.println("Такой операции нет");
            }
        }

        scanner.close();
    }
}
