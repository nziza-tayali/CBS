import java.util.InputMismatchException;
import java.util.Scanner;

// Custom Exception 1: Menu option not between 1 and 6
class InvalidMenuOptionException extends Exception {
    public InvalidMenuOptionException(String message) {
        super(message);
    }
}

// Custom Exception 2: Opening balance below minimum requirement
class MinimumBalanceException extends Exception {
    public MinimumBalanceException(String message) {
        super(message);
    }
}

// Custom Exception 3: Account number does not exist
class AccountNotFoundException extends Exception {
    public AccountNotFoundException(String message) {
        super(message);
    }
}

// Custom Exception 4: Deposit amount is zero or negative
class InvalidDepositAmountException extends Exception {
    public InvalidDepositAmountException(String message) {
        super(message);
    }
}

// Custom Exception 5: Customer name is left blank
class EmptyCustomerNameException extends Exception {
    public EmptyCustomerNameException(String message) {
        super(message);
    }
}

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean infiniteLoop = true;
        double[] accountBalance = new double[1000];
        String[] accountName = new String[1000];
        int option, size = 100;
        final double MIN_OPENING_BALANCE = 500.0;

        while (infiniteLoop) {
            System.out.println("\nWelcome to Codingal Banking Services");
            System.out.println("Banking Menu: ");
            System.out.println("Select any one option from below. ");
            System.out.println("1-> Add Customer");
            System.out.println("2-> Change Customer Name");
            System.out.println("3-> Check Account Balance");
            System.out.println("4-> Update Account Balance");
            System.out.println("5-> Summary of All Accounts");
            System.out.println("6-> Quit");

            try {
                System.out.print("Enter your option to proceed ahead: ");
                option = sc.nextInt();

                if (option < 1 || option > 6) {
                    throw new InvalidMenuOptionException(
                        "Option " + option + " is not in the menu. Please choose between 1 and 6."
                    );
                }

                if (option == 1) {
                    System.out.println("\nAdd Customer \nMenu->");
                    sc.nextLine(); // clear buffer

                    System.out.print("\nEnter Customer Name: ");
                    String name = sc.nextLine();
                    if (name.trim().isEmpty()) {
                        throw new EmptyCustomerNameException("Customer name cannot be empty.");
                    }

                    System.out.print("Enter Opening Balance Amount (Min 500 Rs): ");
                    double amt = sc.nextDouble();
                    if (amt < MIN_OPENING_BALANCE) {
                        throw new MinimumBalanceException(
                            "Opening balance must be at least " + MIN_OPENING_BALANCE + " Rs."
                        );
                    }

                    accountName[size] = name;
                    accountBalance[size] = amt;

                    System.out.println("Account created successfully. \n");
                    System.out.println("Account Details:- \n");
                    System.out.println("Account Number: " + size);
                    System.out.println("Account Name: " + accountName[size]);
                    System.out.println("Account Balance: " + accountBalance[size] + " Rs \n");
                    System.out.println("=================================");

                    size = size + 1;

                } else if (option == 2) {
                    System.out.println("\nChange Customer Name Menu");
                    System.out.print("\nEnter your Account Number: ");
                    int accountIndex = sc.nextInt();
                    sc.nextLine(); // clear buffer

                    if (accountIndex < 100 || accountIndex >= size) {
                        throw new AccountNotFoundException("Account " + accountIndex + " does not exist.");
                    }

                    String temp = accountName[accountIndex];
                    System.out.print("Enter the new name: ");
                    String name = sc.nextLine();
                    if (name.trim().isEmpty()) {
                        throw new EmptyCustomerNameException("New customer name cannot be empty.");
                    }

                    accountName[accountIndex] = name;
                    System.out.println("Name is successfully updated from " + temp + " to " + name + ". \n");
                    System.out.println("=================================");

                } else if (option == 3) {
                    System.out.println("\nCheck Account Balance Menu");
                    System.out.print("\nEnter your Account Number: ");
                    int accountIndex = sc.nextInt();

                    if (accountIndex < 100 || accountIndex >= size) {
                        throw new AccountNotFoundException("Account " + accountIndex + " does not exist.");
                    }

                    System.out.println(
                        accountName[accountIndex] + " your balance is " + accountBalance[accountIndex] + " Rs."
                    );
                    System.out.println("=================================");

                } else if (option == 4) {
                    System.out.println("\nUpdate Account Balance Menu ");
                    System.out.print("\nEnter your Account Number: ");
                    int accountIndex = sc.nextInt();

                    if (accountIndex < 100 || accountIndex >= size) {
                        throw new AccountNotFoundException("Account " + accountIndex + " does not exist.");
                    }

                    System.out.print("Enter the amount to be deposited: ");
                    double amt = sc.nextDouble();
                    if (amt <= 0) {
                        throw new InvalidDepositAmountException("Deposit amount must be greater than 0 Rs.");
                    }

                    accountBalance[accountIndex] += amt;
                    System.out.println(
                        accountName[accountIndex] + " your updated balance is : " + accountBalance[accountIndex] + " Rs. \n"
                    );
                    System.out.println("=================================");

                } else if (option == 5) {
                    System.out.println("Accounts registered\n");
                    if (size == 100) {
                        System.out.println("No accounts registered yet.");
                    } else {
                        for (int i = 100; i < size; i++) {
                            System.out.println("Account Number: " + i + ", Name: " + accountName[i] + ", Balance: "
                                    + accountBalance[i] + " Rs. \n");
                        }
                    }
                    System.out.println("=================================");

                } else if (option == 6) {
                    System.out.println("Terminating...");
                    System.out.println("Developed & Managed by Aashish@Codingal");
                    System.out.println("Built with ❤ in India");
                    infiniteLoop = false;
                }

            } catch (InvalidMenuOptionException | MinimumBalanceException | AccountNotFoundException
                    | InvalidDepositAmountException | EmptyCustomerNameException e) {
                System.out.println("\nError: " + e.getMessage());
                System.out.println("=================================");
            } catch (InputMismatchException e) {
                System.out.println("\nError: Invalid input type. Please enter numbers where expected.");
                System.out.println("=================================");
                sc.nextLine(); // clear bad token so loop doesn't spin infinitely
            }
        }

        sc.close();
    }
}