import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.List;

public class Main {
    public static void main(String[] args) throws Exception {
        int[] numbers = {400000000, 4000000, 400000, 40000, 4000, 400};

        ExecutorService executor = Executors.newFixedThreadPool(3);

        Future<List<Integer>>[] results = new Future[numbers.length];

        // Sottomettiamo prima i primi 3 task
        for (int i = 0; i < 3; i++) {
            results[i] = executor.submit(new Mytask(numbers[i]));
        }

        // Poi sottomettiamo il resto dei task
        for (int i = 3; i < numbers.length; i++) {
            results[i] = executor.submit(new Mytask(numbers[i]));
        }

        // Recuperiamo i risultati e stampiamo fattori e tempo
        for (int i = 0; i < numbers.length; i++) {
            List<Integer> time = results[i].get();

            int millisecondi = time.get(time.size() - 1);
            List<Integer> factors = time.subList(0, time.size() - 1);

            System.out.println("Fattori di " + numbers[i] + ": " + factors);
            System.out.println("Tempo di esecuzione: " + millisecondi +"tempo in millisecondi\n ");
        }

        executor.shutdown();
    }
}
