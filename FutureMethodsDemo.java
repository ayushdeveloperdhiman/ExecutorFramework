import java.util.concurrent.*;

public class FutureMethodsDemo {

    public static void main(String[] args){

        ExecutorService executorService = Executors.newSingleThreadExecutor();

        Future<Integer> future = executorService.submit(() -> {

            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                System.out.println("Exception occurred: " + e);
            }
            Thread.sleep(2000);
            return 42;
        });

        future.cancel(true);
        System.out.println(future.isCancelled());
        System.out.println(future.isDone());

//        Integer i = null;
//        try {
//            System.out.println(future.isDone());
//            i = future.get(1, TimeUnit.SECONDS);
//            System.out.println(i);
//        } catch (TimeoutException | InterruptedException | ExecutionException e) {
//            System.out.println("Exception occurred: " + e);
//        }
        executorService.shutdown();
    }
}
