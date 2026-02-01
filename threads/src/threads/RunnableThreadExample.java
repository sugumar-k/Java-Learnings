package src.threads;

class RunnableThread implements Runnable {
    //Runnable is a interface so we need to impleament
    public  void  run(){
        for (int i = 0; i < 10; i++) {
            System.out.println("runnable thread Example");
            System.out.println(Thread.currentThread().getName());
        }
    }
}

public class RunnableThreadExample {
    public static void main(String[] args) {
        RunnableThread a = new RunnableThread();
        //Runnable Interface dont have start method so we need to create a thread object by passing runnable object
        Thread t1 = new Thread(a);
        //setName is used for setting name to thread.
        t1.setName("Runnable-Thread-1");
        
        t1.start();
    }
    
}
