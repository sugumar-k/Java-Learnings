package src.threads;

class EvenOddThread implements Runnable{
private int start;

EvenOddThread(int start) {
    this.start = start;
}

public void run() {
    for (int i = start; i < 10;i+=2){
        System.out.println(Thread.currentThread().getName() + ": " + i);
        try {
            //sleepmethod is used to pause the excetion
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class EvenOddThreadExample {
    public static void main(String[] args) {
        Thread t1 = new Thread(new EvenOddThread(1), "odd Thread");
        Thread t2 = new Thread(new EvenOddThread(2), "even Thread");
        //set priority is used to set priority of execution.
        t2.setPriority(10);
        t1.setPriority(Thread.MIN_PRIORITY);
        t1.start();
        t2.start();
    }
}

//synchronized is used to avoid thread collapse while operating with same object same time 
//join() method is used to to say wait untill the thread stops.
//wait() is used to ask thread to wait 
//notify() is used to restart the thread.
