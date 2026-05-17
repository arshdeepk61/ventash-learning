package exceptionHandling;
/*
🔥 How all 3 work together
Keyword	Role
throw	Actually creates & sends exception
throws	Declares risk in method signature
try-catch	Handles exception safely
🔥 Real-Life Analogy

💳 ATM System:

throw → ATM stops transaction and raises error
throws → ATM warns “transaction may fail”
try-catch → User handles error and continues
*/

public class Main {

    public static void main(String[] args) {

        BankAccount account = new BankAccount();

        try {
            // calling method that may throw exception
            account.withdraw(1500);
        }
        catch (InsufficientBalanceException e) {
            // handling exception
            System.out.println("Exception handled: " + e.getMessage());
        }

        System.out.println("Program continues normally...");

        // Second example: throws keyword with age validation
        AgeValidator validator = new AgeValidator();

        try {
            validator.checkVotingAge(15);
        }
        catch (InvalidAgeException e) {
            System.out.println("Exception handled: " + e.getMessage());
        }
    }
}
