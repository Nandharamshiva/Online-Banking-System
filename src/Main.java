import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();

        while (true) {
            System.out.println("\n===== ONLINE BANKING SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter Name: ");
                String name = sc.next();
                System.out.print("Set 4-digit PIN: ");
                int pin = sc.nextInt();

                int accNum = bank.createAccount(name, pin);
                System.out.println("Account Created Successfully!");
                System.out.println("Your Account Number: " + accNum);
            }

            else if (choice == 2) {
                System.out.print("Enter Account Number: ");
                int accNum = sc.nextInt();
                System.out.print("Enter PIN: ");
                int pin = sc.nextInt();

                Account acc = bank.login(accNum, pin);

                if (acc == null) {
                    System.out.println("Invalid account or PIN!");
                } else {
                    System.out.println("Login Successful! Welcome " + acc.getName());

                    while (true) {
                        System.out.println("\n--- Banking Menu ---");
                        System.out.println("1. Check Balance");
                        System.out.println("2. Deposit");
                        System.out.println("3. Withdraw");
                        System.out.println("4. Transfer Money");
                        System.out.println("5. Logout");
                        System.out.print("Choose: ");
                        int c = sc.nextInt();

                        if (c == 1) {
                            System.out.println("Current Balance: ₹" + acc.getBalance());
                        }

                        else if (c == 2) {
                            System.out.print("Enter amount: ");
                            double amt = sc.nextDouble();
                            acc.deposit(amt);
                            System.out.println("Amount Deposited!");
                        }

                        else if (c == 3) {
                            System.out.print("Enter amount: ");
                            double amt = sc.nextDouble();
                            if (acc.withdraw(amt))
                                System.out.println("Withdrawal Successful!");
                            else
                                System.out.println("Insufficient Balance!");
                        }

                        else if (c == 4) {
                            System.out.print("Enter Receiver Account Number: ");
                            int rAccNum = sc.nextInt();
                            Account receiver = bank.getAccount(rAccNum);

                            if (receiver == null) {
                                System.out.println("Receiver Account Not Found!");
                            } else {
                                System.out.print("Amount: ");
                                double amt = sc.nextDouble();

                                if (acc.transfer(receiver, amt))
                                    System.out.println("Transfer Successful!");
                                else
                                    System.out.println("Insufficient Balance!");
                            }
                        }

                        else if (c == 5) {
                            System.out.println("Logged Out!");
                            break;
                        }
                    }
                }
            }

            else if (choice == 3) {
                System.out.println("Thank you for using the system!");
                break;
            }
        }
    }
}
