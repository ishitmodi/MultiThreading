package multithreading;

// import java.util.logging.Level;
// import java.util.logging.Logger;

public class MultiThreading extends Thread  
{

    public MultiThreading(String name)
    {
        super(name);
    }
    @Override
    public void run()
    {
        // System.out.println("Thread Is Running.....");
        for (int i = 1; i <= 5; i++)
        {
            String a = " ";
            for (int j = 0; j < 10000; j++)
            {
                a += "a";
            }
            System.out.println(Thread.currentThread().getName() + " - Priority: " + Thread.currentThread().getPriority() + " - Count " + i);
            try
            {
                Thread.sleep(100);
            }
            catch(Exception e)
            {
                System.out.println(e);
            }
            // try
            // {
            //    Thread.sleep(1000);
            // }
            // catch (InterruptedException ex)
            // {
            // Logger.getLogger(MultiThreading.class.getName()).log(Level.SEVERE, null, ex);
            // throw new RuntimeException(ex);
            // }
            // System.out.println(i);
        }
    }
    
    public static void main(String[] args) throws InterruptedException 
    {
        // MultiThreading t1 = new MultiThreading();
        // t1.start();
        // t1.join();
        // System.out.println("H");
        MultiThreading l = new MultiThreading("LOW PRIORITY");
        MultiThreading m = new MultiThreading("MEDIUM PRIORITY");
        MultiThreading h = new MultiThreading("HIGH PRIORITY");
        l.setPriority(Thread.MIN_PRIORITY);
        m.setPriority(Thread.NORM_PRIORITY);
        h.setPriority(Thread.MAX_PRIORITY);
        l.start();
        m.start();
        h.start();
    }
}
