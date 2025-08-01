import java.util.concurrent.*;

public class Main2 {

    public static void main(String[] args) throws ExecutionException, InterruptedException {

        ExecutorService executorService = Executors.newSingleThreadExecutor();
        Future<?> future = executorService.submit(() -> System.out.println("Hello"));
        future.get();

        Future<String> submit = executorService.submit(() -> System.out.println("Hello"), "Success");
        System.out.println(submit.get());
        executorService.shutdown();
    }
}
