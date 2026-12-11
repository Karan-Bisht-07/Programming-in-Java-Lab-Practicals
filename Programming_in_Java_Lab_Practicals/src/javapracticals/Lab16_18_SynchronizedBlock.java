package javapracticals;

// Lab 16-18 : SynchronizedBlock
import java.util.*;
public class Lab16_18_SynchronizedBlock {
    int a,b;
    final Object lockA=new Object(),lockB=new Object();
    void first() {
        synchronized(lockA) {
            a++;
        }
    }
    void second() {
        synchronized(lockB) {
            b++;
        }
    }
    synchronized void both(boolean first) {
        if(first)a++;
        else b++;
    }
    static void test(boolean block)throws Exception {
        Lab16_18_SynchronizedBlock s=new Lab16_18_SynchronizedBlock();
        Thread x=new Thread(()-> {
            for(int i=0;i<10000;i++)if(block)s.first();else s.both(true);
        }
        );
        Thread y=new Thread(()-> {
            for(int i=0;i<10000;i++)if(block)s.second();else s.both(false);
        }
        );
        x.start();
        y.start();
        x.join();
        y.join();
        System.out.println("Block="+block+": "+s.a+" "+s.b);
    }
    public static void main(String[] args)throws Exception {
        test(true);
        test(false);
    }
}
