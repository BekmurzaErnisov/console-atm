import java.util.ArrayList;

public class Account {
    private final String owner;
    private long balance;
    private final ArrayList<String> history = new ArrayList<>();

    public Account(String owner, long startBalance) {
        this.owner = owner;
        this.balance = startBalance;
    }

    public String getOwner() {
        return owner;
    }

    public long getBalance() {
        return balance;
    }

    public ArrayList<String> getHistory() {
        return history;
    }

    public boolean deposit(long amount) {
        if (amount <= 0) {
            return false;
        }
        balance += amount;
        history.add("Пополнение: +" + amount + " сом");
        return true;
    }

    public boolean withdraw(long amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        history.add("Снятие: -" + amount + " сом");
        return true;
    }
}