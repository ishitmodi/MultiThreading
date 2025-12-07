package multithreading;

public class InterruptMethod extends Thread
{
    @Override
    public void run()
    {
        // try
        // {
        //  Thread.sleep(1000);
        //  System.out.println("Thread Is Running");
        // }
        // catch (InterruptedException ex)
        // {
        //  System.out.println("Thread Interrupted: " + ex);
        // }
        for (int i = 0; i < 5; i++)
        {
            System.out.println(Thread.currentThread().getName() + " is running ");        
            Thread.yield();
        }
    }
    
    public static void main(String[] args) throws InterruptedException
    {
        InterruptMethod im = new InterruptMethod();
        InterruptMethod im2 = new InterruptMethod();
        im.start();
        im2.start();
        // im.interrupt();
    }
}
