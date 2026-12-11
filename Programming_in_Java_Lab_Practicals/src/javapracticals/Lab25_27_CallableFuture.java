package javapracticals;

// Lab 25-27 : CallableFuture
import java.util.concurrent.*;
public class Lab25_27_CallableFuture {
    public static void main(String[] args)throws Exception {
        ExecutorService pool=Executors.newFixedThreadPool(3);
        try {
            Future<Integer> a=pool.submit(()-> {
                int f=1;for(int i=1;i<=5;i++)f*=i;return f;
            }
            );
            Future<Integer>b=pool.submit(()->7*7);
            Future<Integer>c=pool.submit(()->10+20);
            System.out.println(a.get()+" "+b.get()+" "+c.get());
        }
        finally {
            pool.shutdown();
        }
        ScheduledExecutorService s=Executors.newSingleThreadScheduledExecutor();
        s.schedule(()->System.out.println("Delayed task"),1,TimeUnit.SECONDS);
        s.shutdown();
    }
}
