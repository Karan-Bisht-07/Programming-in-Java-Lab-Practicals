package javapracticals;

// Lab 22-24 : ThreadPool
import java.util.concurrent.*;
public class Lab22_24_ThreadPool {
    public static void main(String[] args)throws Exception {
        ExecutorService pool=Executors.newFixedThreadPool(3);
        for(int i=1;i<=5;i++) {
            final int n=i;
            pool.submit(()->System.out.println("Task "+n+" on "+Thread.currentThread().getName()));
        }
        pool.shutdown();
        if(!pool.awaitTermination(5,TimeUnit.SECONDS))pool.shutdownNow();
    }
}
