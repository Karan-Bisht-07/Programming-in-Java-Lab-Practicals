package javapracticals;

// Lab 04-06 : Threads
import java.util.*;
public class Lab04_06_Threads {
    static class Worker extends Thread {
        public void run() {
            work();
        }
    }
    static class RunnableWorker implements Runnable {
        public void run() {
            work();
        }
    }
    static void work() {
        for(int i=1;i<=5;i++)System.out.println(Thread.currentThread().getName()+" "+i);
    }
    public static void main(String[] args) {
        new Worker().start();
        new Thread(new RunnableWorker(),"Runnable worker").start();
    }
}
