import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BankAccount account = null;

        while (true) {

            System.out.println("\n================================");
            System.out.println("       ABC BANK SYSTEM");
            System.out.println("================================");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. Account Details");
            System.out.println("6. Transaction History");
            System.out.println("7. Exit");

            System.out.print("\nEnter your choice: ");

            int choice;

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
                continue;
            }

            switch (choice) {

                case 1:
                    if (account == null) {

                        System.out.print("Enter Account Holder Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Account Number: ");

                        try {
                            long number = Long.parseLong(sc.nextLine());

                            if (number <= 0) {
                                System.out.println("Invalid account number!");
                                break;
                            }

                            account = new BankAccount(name, number, 0);

                            System.out.println("Account created successfully!");

                        } catch (NumberFormatException e) {
                            System.out.println("Invalid account number!");
                        }

                    } else {
                        System.out.println("Account already exists!");
                    }
                    break;

                case 2:
                    if (account != null) {

                        System.out.print("Enter deposit amount: ");

                        try {
                            double amount = Double.parseDouble(sc.nextLine());
                            account.deposit(amount);
                        } catch (NumberFormatException e) {
                            System.out.println("Please enter a valid amount!");
                        }

                    } else {
                        System.out.println("Please create an account first!");
                    }
                    break;

                case 3:
                    if (account != null) {

                        System.out.print("Enter withdrawal amount: ");

                        try {
                            double amount = Double.parseDouble(sc.nextLine());
                            account.withdraw(amount);
                        } catch (NumberFormatException e) {
                            System.out.println("Please enter a valid amount!");
                        }

                    } else {
                        System.out.println("Please create an account first!");
                    }
                    break;

                case 4:
                    if (account != null) {
                        account.checkBalance();
                    } else {
                        System.out.println("Please create an account first!");
                    }
                    break;

                case 5:
                    if (account != null) {
                        account.displayDetails();
                    } else {
                        System.out.println("Please create an account first!");
                    }
                    break;

                case 6:
                    if (account != null) {
                        account.showTransactionHistory();
                    } else {
                        System.out.println("Please create an account first!");
                    }
                    break;

                case 7:
                    System.out.println("Thank you for using ABC Bank!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
