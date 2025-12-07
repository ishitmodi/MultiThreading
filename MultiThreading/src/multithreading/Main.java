package multithreading;

public class Main
{
    public static void main(String[] args)
    {
        BankAccount ba = new BankAccount();
        Runnable tast = new Runnable()
        {
            @Override
            public void run()
            {
                ba.withdraw(50);
            }
            
        };
        Thread t1 = new Thread("Thread 1");
        Thread t2 = new Thread("Thread 2");
    }
}
