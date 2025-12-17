package javaProject;

import java.util.Scanner;

public class atm {
    static Scanner sc = new Scanner(System.in);

    static user_list ll = new user_list();
    static user_array ar = new user_array();
    static user_bst bst = new user_bst();

    public static void main(String[] args) {
        while (true) {
            System.out.println("ATM Main Menu");
            System.out.println("1. Signup New Account");
            System.out.println("2. Login Existing Account");
            System.out.println("3. Delete Account");
            System.out.println("4. Exit Program");
            System.out.print("Enter your choice: ");

            String ch = sc.next();
            switch (ch) {
                case "1":
                    signup();
                    break;
                case "2":
                    login();
                    break;
                case "3":
                    delete_acc();
                    break;
                case "4":
                    return;
                default:
                    System.out.println("Invalid choice entered");
            }
        }
    }

    static void signup() {
        System.out.print("Enter account number: ");
        String acc = sc.next();
        if (get_user(acc) != null) {
            System.out.println("Account already exists");
            return;
        }
        System.out.print("Enter full name: ");
        String nm = sc.next();
        System.out.print("Enter 4 digit PIN number: ");
        int pin = sc.nextInt();
        while (pin < 1000 || pin > 9999) {
            System.out.println("PIN must be exactly 4 digits");
            pin = sc.nextInt();
        }
        System.out.print("Enter opening balance: ");
        double b = sc.nextDouble();
        user u = new user(acc, nm, pin, b);
        ll.add_usr(u);
        ar.add_user(u);
        bst.add_bst(u);
        System.out.println("Signup completed successfully");
    }

    static user get_user(String acc) {
        user u;
        u = ll.find_usr(acc);
        if (u != null)
            return u;
        u = ar.find_user(acc);
        if (u != null)
            return u;
        return bst.find_bst(acc);
    }

    static void login() {
        System.out.print("Enter account number: ");
        String acc = sc.next();
        user u = get_user(acc);
        if (u == null) {
            System.out.println("Account not found");
            return;
        }
        System.out.print("Enter PIN number: ");
        int pin = sc.nextInt();
        if (u.pin_no != pin) {
            System.out.println("Incorrect PIN entered");
            return;
        }

        while (true) {
            System.out.println("\nWelcome " + u.full_name);
            System.out.println("1. Check account balance");
            System.out.println("2. Deposit amount");
            System.out.println("3. Withdraw amount");
            System.out.println("4. Transfer money");
            System.out.println("5. Update account details");
            System.out.println("6. Logout");
            System.out.print("Enter your choice: ");

            String ch = sc.next();
            switch (ch) {
                case "1":
                    System.out.println("Your current balance is: " + u.bal_amt);
                    break;
                case "2":
                    deposit(u);
                    break;
                case "3":
                    withdraw(u);
                    break;
                case "4":
                    transferMoney(u.acc_no);
                    break;
                case "5":
                    update_user(u);
                    break;
                case "6":
                    return;
                default:
                    System.out.println("Invalid choice entered");
            }
        }
    }

    static void update_user(user u) {
        System.out.println("Press 1 to update full name");
        System.out.println("Press 2 to update PIN number");
        System.out.print("Enter your choice: ");
        String c = sc.next();

        if (c.equals("1")) {
            System.out.print("Enter new full name: ");
            u.full_name = sc.next();
            System.out.println("Name updated successfully");
        } else if (c.equals("2")) {
            System.out.print("Enter new 4 digit PIN number: ");
            int np = sc.nextInt();
            while (np < 1000 || np > 9999) {
                System.out.println("PIN must be exactly 4 digits");
                np = sc.nextInt();
            }
            u.pin_no = np;
            System.out.println("PIN updated successfully");
        } else {
            System.out.println("Invalid choice entered");
        }
    }

    static void delete_acc() {
        System.out.print("Enter account number to delete: ");
        String acc = sc.next();
        user sender = get_user(acc);
        if (sender == null) {
            System.out.println("account not found");
            return;
        }
        ll.del_usr(acc);
        ar.del_user(acc);
        bst.del_bst(acc);
        System.out.println("Account deleted successfully");
    }

    static void deposit(user u) {
        System.out.print("Enter deposit amount: ");
        double a = sc.nextDouble();
        if (a <= 0) {
            System.out.println("Invalid deposit amount");
            return;
        }
        u.bal_amt += a;
        System.out.println("Deposit completed successfully");
    }

    static void withdraw(user u) {
        System.out.print("Enter withdraw amount: ");
        double a = sc.nextDouble();
        if (a <= 0 || a > u.bal_amt) {
            System.out.println("Invalid withdraw amount");
            return;
        }
        u.bal_amt -= a;
        System.out.println("Withdrawal completed successfully");
    }

    static void transferMoney(String acc) {
        user sender = get_user(acc);
        if (sender == null) {
            System.out.println("Sender account not found");
            return;
        }
        System.out.print("Enter receiver account number: ");
        String accNo = sc.next();
        user receiver = get_user(accNo);
        if (receiver == null) {
            System.out.println("Receiver account not found");
            return;
        }
        if (sender.acc_no.equals(receiver.acc_no)) {
            System.out.println("Cannot transfer money to the same account");
            return;
        }
        System.out.print("Enter transfer amount: ");
        double amt = sc.nextDouble();
        if (amt <= 0) {
            System.out.println("Invalid transfer amount");
            return;
        }
        if (amt > sender.bal_amt) {
            System.out.println("Insufficient account balance");
            return;
        }
        sender.bal_amt -= amt;
        receiver.bal_amt += amt;
        System.out.println("Money transferred successfully");
    }
}
