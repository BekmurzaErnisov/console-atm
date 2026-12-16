import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static final String PIN = "1234";
    private static final int MAX_PIN_ATTEMPTS = 3;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!checkPin(scanner)) {
            System.out.println("Карта заблокирована. Обратитесь в банк.");
            return;
        }

        Account account = new Account("Клиент", 1000);
        System.out.println("Добро пожаловать, " + account.getOwner() + "!");

        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> System.out.println("Ваш баланс: " + account.getBalance() + " сом");
                case "2" -> deposit(scanner, account);
                case "3" -> withdraw(scanner, account);
                case "4" -> printHistory(account);
                case "0" -> running = false;
                default -> System.out.println("Нет такого пункта, попробуйте еще раз.");
            }
        }

        System.out.println("Спасибо, что пользуетесь нашим банкоматом!");
    }

    private static boolean checkPin(Scanner scanner) {
        for (int attempt = 1; attempt <= MAX_PIN_ATTEMPTS; attempt++) {
            System.out.print("Введите PIN-код: ");
            String input = scanner.nextLine();
            if (input.equals(PIN)) {
                return true;
            }
            int left = MAX_PIN_ATTEMPTS - attempt;
            System.out.println("Неверный PIN. Осталось попыток: " + left);
        }
        return false;
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("1 - Баланс");
        System.out.println("2 - Пополнить");
        System.out.println("3 - Снять");
        System.out.println("4 - История операций");
        System.out.println("0 - Выход");
        System.out.print("Выберите пункт: ");
    }

    private static long readAmount(Scanner scanner) {
        while (true) {
            System.out.print("Введите сумму (сом): ");
            String input = scanner.nextLine().trim();
            try {
                return Long.parseLong(input);
            } catch (NumberFormatException e) {
                System.out.println("Это не число. Введите сумму цифрами.");
            }
        }
    }

    private static void deposit(Scanner scanner, Account account) {
        long amount = readAmount(scanner);
        if (account.deposit(amount)) {
            System.out.println("Готово. Баланс: " + account.getBalance() + " сом");
        } else {
            System.out.println("Сумма должна быть больше нуля.");
        }
    }

    private static void withdraw(Scanner scanner, Account account) {
        long amount = readAmount(scanner);
        if (amount <= 0) {
            System.out.println("Сумма должна быть больше нуля.");
        } else if (account.withdraw(amount)) {
            System.out.println("Заберите деньги. Баланс: " + account.getBalance() + " сом");
        } else {
            System.out.println("Недостаточно средств. Баланс: " + account.getBalance() + " сом");
        }
    }

    private static void printHistory(Account account) {
        ArrayList<String> history = account.getHistory();
        if (history.isEmpty()) {
            System.out.println("Операций пока нет.");
            return;
        }
        System.out.println("История операций:");
        for (int i = 0; i < history.size(); i++) {
            System.out.println((i + 1) + ". " + history.get(i));
        }
    }
}
