package javapracticals;

// Lab 13-15 : Synchronization
import java.util.*;
public class Lab13_15_Synchronization {
    static class Counter {
        int n;
        void increment() {
            n++;
        }
        synchronized void safe() {
            n++;
        }
    }
    static void test(boolean safe)throws Exception {
        Counter c=new Counter();
        Runnable r=()-> {
            for(int i=0;i<100000;i++) {
                if(safe)c.safe();
                else c.increment();
            }
        }
        ;
        Thread a=new Thread(r),b=new Thread(r);
        a.start();
        b.start();
        a.join();
        b.join();
        System.out.println("Safe="+safe+" result="+c.n+" expected=200000");
    }
    public static void main(String[] args)throws Exception {
        test(false);
        test(true);
    }
}
