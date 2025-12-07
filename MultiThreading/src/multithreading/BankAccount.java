package multithreading;

import java.util.logging.Level;
import java.util.logging.Logger;

public class BankAccount
{
    private int balance = 100;
    
    public void withdraw(int amount)
    {
        System.out.println(Thread.currentThread().getName() + "attempting to withdraw" + amount);
        if(balance>amount)
        {
            System.out.println(Thread.currentThread().getName() + "Proceeding with withdrawal");
            try
            {
                Thread.sleep(3000);
            }
            catch (InterruptedException ex)
            {
                Logger.getLogger(BankAccount.class.getName()).log(Level.SEVERE, null, ex);
            }
            balance -= amount;
            System.out.println(Thread.currentThread().getName() + "Completed Withdrawal" + balance);

        }
        else
        {
            System.out.println(Thread.currentThread().getName() + "Balance insufficient");
        }
    }
}
