package multithreading;

public class Synchronization
{
    public static void main(String args[])
    {
    Counter counter = new Counter();
    
    SynchronizationThread st1 = new SynchronizationThread(counter);
    SynchronizationThread st2 = new SynchronizationThread(counter);
    
    st1.start();
    st2.start();
    
    try
    {
        st1.join();
        st2.join();
    }
    
    catch(Exception e)
    {
        System.out.println(e);
    }
    
        System.out.println(counter.getCount());
    }
}
