package javapracticals;

// Lab 10-12 : ThreadLifecycle
import java.util.*;
public class Lab10_12_ThreadLifecycle {
    public static void main(String[] args)throws Exception {
        java.util.concurrent.CountDownLatch ready=new java.util.concurrent.CountDownLatch(1);
        Thread t=new Thread(()-> {
            ready.countDown();try {
                Thread.sleep(500);
            }
            catch(InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        );
        System.out.println(t.getState());
        t.start();
        System.out.println(t.getState());
        ready.await();
        Thread.sleep(50);
        System.out.println(t.getState());
        t.join();
        System.out.println(t.getState());
        Thread daemon=new Thread(()->System.out.println("Daemon running"));
        daemon.setDaemon(true);
        daemon.setPriority(Thread.MIN_PRIORITY);
        System.out.println("Daemon: "+daemon.isDaemon()+" priority: "+daemon.getPriority());
        daemon.start();
        daemon.join();
    }
}
