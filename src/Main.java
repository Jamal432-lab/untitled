import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BankService service = new BankService();

        int choice = 0;

        while (choice != 7) {

            System.out.println("\n=== BANK MENU ===");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Transfer");
            System.out.println("6. Transaction History");
            System.out.println("7. Exit");
            System.out.print("Choose: ");

            choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Account Number: ");
                int accNo = sc.nextInt();
                sc.nextLine();

                System.out.print("Owner Name: ");
                String name = sc.nextLine();

                service.createAccount(accNo, name);

            } else if (choice == 2) {
                System.out.print("Account Number: ");
                int accNo = sc.nextInt();

                System.out.print("Amount: ");
                double amt = sc.nextDouble();



            } else if (choice == 3) {
                System.out.print("Account Number: ");
                int accNo = sc.nextInt();

                System.out.print("Amount: ");
                double amt = sc.nextDouble();

                service.withdraw(accNo, amt);

            } else if (choice == 4) {
                System.out.print("Account Number: ");
                int accNo = sc.nextInt();

                service.checkBalance(accNo);

            } else if (choice == 5) {
                System.out.print("From Account: ");
                int from = sc.nextInt();

                System.out.print("To Account: ");
                int to = sc.nextInt();

                System.out.print("Amount: ");
                double amt = sc.nextDouble();

                service.transfer(from, to, amt);

            } else if (choice == 6) {
                System.out.print("Account Number: ");
                int accNo = sc.nextInt();

                service.showHistory(accNo);

            } else if (choice == 7) {
                System.out.println("Goodbye");

            } else {
                System.out.println("Invalid option");
            }
        }

        sc.close();
    }
}