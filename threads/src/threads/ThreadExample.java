package src.threads;

//threads are used to execute multiple operations at same time parellely.

class Example1 extends Thread {
    //we can make a thread object by extending class thread.
    //thread classes must extend method run cause it Thread Class extends Interface Runnable
    public void run() {
        for (int i = 0; i < 1000; i++) {
            System.out.println("Example:1");
        }
    }
}

class Example2 extends Thread {
    public void run() {
        for (int i = 0; i < 1000; i++) {
            System.out.println("Example:2");
        }
    }
}

public class ThreadExample {
    public static void main(String[] args) {
        System.out.println("Threads: Using Extends Thread Class");
        Example1 a = new Example1();
        Example2 b = new Example2();

        //start method is used to run thread.
        a.start();
        b.start();
    }

}