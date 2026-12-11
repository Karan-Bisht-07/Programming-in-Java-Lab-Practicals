package javapracticals;

// Lab 07-09 : ThreadControl
import java.util.*;
public class Lab07_09_ThreadControl {
    public static void main(String[] args)throws InterruptedException {
        Thread a=new Thread(()-> {
            try {
                Thread.sleep(200);System.out.println("Task A done");
            }
            catch(InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        );
        Thread b=new Thread(()-> {
            try {
                Thread.sleep(5000);
            }
            catch(InterruptedException e) {
                System.out.println("Task B interrupted");
            }
        }
        );
        Thread c=new Thread(()->System.out.println("Task C done"));
        a.start();
        b.start();
        a.join();
        System.out.println("Joined A");
        b.interrupt();
        b.join();
        c.start();
        c.join();
    }
}
