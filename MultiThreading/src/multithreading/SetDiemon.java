package multithreading;

public class SetDiemon extends Thread
{

    @Override
    public void run()
    {
        while(true)
        {
            System.out.println("Hello World");
        }
    }
    public static void main(String[] args)
    {
        SetDiemon t1 = new SetDiemon();
        t1.setDaemon(true);
        t1.start();
        System.out.println("MAIN DONE");
    }
}


// Daemon Threads are those threads which runs on background in java