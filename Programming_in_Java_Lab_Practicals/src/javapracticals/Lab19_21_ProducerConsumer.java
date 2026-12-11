package javapracticals;

// Lab 19-21 : ProducerConsumer
import java.util.*;
public class Lab19_21_ProducerConsumer {
    final Queue<Integer> q=new LinkedList<>();
    synchronized void put(int n)throws InterruptedException {
        while(q.size()==3)wait();
        q.add(n);
        System.out.println("Produced "+n+" buffer "+q);
        notifyAll();
    }
    synchronized void take()throws InterruptedException {
        while(q.isEmpty())wait();
        System.out.println("Consumed "+q.remove()+" buffer "+q);
        notifyAll();
    }
    public static void main(String[] args)throws Exception {
        Lab19_21_ProducerConsumer b=new Lab19_21_ProducerConsumer();
        Thread p=new Thread(()-> {
            try {
                for(int i=1;i<=10;i++)b.put(i);
            }
            catch(InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        );
        Thread c=new Thread(()-> {
            try {
                for(int i=1;i<=10;i++)b.take();
            }
            catch(InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        );
        p.start();
        c.start();
        p.join();
        c.join();
    }
}
