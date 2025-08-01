import java.util.concurrent.*;

public class FutureDemo {

    public static void main(String[] args) throws ExecutionException, InterruptedException {

        ExecutorService executorService = Executors.newSingleThreadExecutor();

        Future<Integer> future = executorService.submit(() -> 42);
        System.out.println(future.get());
        if (future.isDone()){
            System.out.println("Task is done");
        }
        Callable<String> callable = () -> "Hello";
        Future<String> future1 = executorService.submit(callable);
        System.out.println(future1.get());
        executorService.shutdown();
    }
}
