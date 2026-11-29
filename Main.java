public class Main {

    public static void main(String[] args) {

        BankAccountDAO dao = new BankAccountDAO();

        SavingsAccount s1 =
                new SavingsAccount(
                        101,
                        "Dharani",
                        50000);

        CurrentAccount c1 =
                new CurrentAccount(
                        102,
                        "Pranay",
                        70000);

        dao.insertAccount(s1, "Savings");
        dao.insertAccount(c1, "Current");

        System.out.println("\nBefore Transaction");
        dao.searchAccount(101);

        dao.deposit(101, 5000);

        dao.withdraw(101, 2000);

        System.out.println("\nAfter Transaction");
        dao.searchAccount(101);

        System.out.println(
                "\nSavings Interest : "
                + s1.calculateInterest());

        System.out.println(
                "Current Interest : "
                + c1.calculateInterest());
    }
}