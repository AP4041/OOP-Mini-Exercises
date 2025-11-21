import java.util.Scanner;

/**
 * ?? BANK ACCOUNT MANAGEMENT SYSTEM
 * 
 * ?? DESCRIPTION:
 * Create a complete bank account system that demonstrates encapsulation, 
 * validation, and basic banking operations.
 * 
 * ?? LEARNING OBJECTIVES:
 * - Understand encapsulation with private fields
 * - Implement input validation
 * - Practice method design and error handling
 * - Learn to maintain object state consistency
 * 
 * ?? REQUIREMENTS:
 * 
 * BankAccount Class:
 * ? Private fields:
 *    - accountNumber (String): unique identifier
 *    - accountHolder (String): customer name
 *    - balance (double): current account balance
 *    - accountType (String): \"SAVINGS\" or \"CHECKING\"
 * 
 * ? Constructor:
 *    - BankAccount(accountNumber, accountHolder, initialBalance, accountType)
 *    - Validate: initialBalance >= 0, accountType must be valid
 * 
 * ? Public Methods:
 *    - deposit(amount): Add money to account
 *      ? Validate: amount must be positive
 *      ? Return: success/failure message
 *    
 *    - withdraw(amount): Remove money from account
 *      ? Validate: amount must be positive AND <= balance
 *      ? Return: success/failure message
 *    
 *    - transfer(targetAccount, amount): Send money to another account
 *      ? Validate: amount must be positive AND <= balance
 *      ? Update both accounts
 *    
 *    - getAccountInfo(): Return formatted account details
 *    - getBalance(): Return current balance
 * 
 * ? Validation Rules:
 *    - No negative balances allowed
 *    - No negative transaction amounts
 *    - Account type must be valid
 * 
 * ?? EXTRA CHALLENGE:
 * - Add transaction history with timestamps
 * - Implement interest calculation for savings accounts
 * - Add overdraft protection for checking accounts
 * 
 * ?? IMPLEMENTATION TIPS:
 * 1. Start by defining the class with private fields
 * 2. Implement constructor with validation
 * 3. Create getter methods first
 * 4. Implement deposit() with validation
 * 5. Implement withdraw() with balance check
 * 6. Add transfer() method last
 * 7. Test each method thoroughly
 */

import java.util.Scanner;

public class HowToDo {
    // This file contains the exercise description and requirements
    // Use this as a guide to implement your solution
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);
        System.out.print("Enter a number of account:");
        int n = scanner.nextInt();
        scanner.nextLine();
        BankAccount[] accounts = new BankAccount[n];  

        for(int i = 0; i < n; i++) {
            System.out.println("\naccount" + (i+1) );

            System.out.println("accountNumber:");
            String accountNumber = scanner.nextLine();

            System.out.println("accountHolder:");
            String accountHolder = scanner.nextLine();

            System.out.println("balance:");
            double balance = scanner.nextDouble();
            scanner.nextLine();

             System.out.println("accountType(SAVINGS OR CHECKING):");
            String accountType = scanner.nextLine();

            accounts[i] = new BankAccount(accountNumber, accountHolder, balance, accountType);
        }
        boolean exit = false;
        BankAccount current = null;
        while(!exit){
            System.out.println("choice one account:");
            int idx = scanner.nextInt() - 1;
            scanner.nextLine();

            if (idx < 0 || idx >= n) {
                System.out.println("invalid account!");
                continue;
            }
            current = accounts[idx];
        

            boolean back = false;
            while (!back) {
                System.out.println("Choose an operation:");
                System.out.println("1. Deposit");
                System.out.println("2. Withdraw");
                System.out.println("3. Transfer");
                System.out.println("4. Show Account Info");
                System.out.println("5. Exit");

                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1:
                        System.out.println("Enter deposit amount:");
                        double dep = scanner.nextInt();
                        scanner.nextLine();
                        System.out.println(current.deposit(dep));
                        break;
                    case 2:
                        System.out.println("whithdraw amout: ");
                        double w = scanner.nextDouble();
                        scanner.nextLine();
                        System.out.println(current.withdraw(w));
                        break;
                    case 3:
                        System.out.println("Destination account number:");
                        int targetidx = scanner.nextInt() - 1;
                        scanner.nextLine();
                        if(targetidx < 0 || targetidx >= n){
                            System.out.println("Invaild!");
                            break;
                        }
                        System.out.println("treansfer amout: ");
                        double t = scanner.nextInt();
                        scanner.nextLine();
                        System.out.println(current.transfer(accounts[targetidx], t));
                        break;
                    case 4:
                        System.out.println(current.getAccountInfo());
                        break;
                    case 5:
                        back = true;
                        exit = true;
                        break;
                    default:
                        System.out.println("Invalid choice!");
                        break;
                }
            }   
        } 
    }
}
