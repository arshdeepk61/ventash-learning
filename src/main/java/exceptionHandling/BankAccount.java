package exceptionHandling;

class BankAccount {

    int balance = 1000;

    void withdraw(int amount) throws InsufficientBalanceException {

        if (amount > balance) {
            // throw = actually throwing exception
            throw new InsufficientBalanceException("Not enough balance!");
        }

        balance = balance - amount;
        System.out.println("Withdrawal successful. Remaining balance: " + balance);
    }
}