import java.util.concurrent.Callable;
import java.util.List;
import java.util.ArrayList;
import java.math.BigInteger;
import java.time.format.DateTimeFormatter;

public class Mytask implements Callable<List<Integer>>,callable {

     int number;
    public Mytask(int number) {
        this.number = number;
    }

    @Override
    public List<Integer> call() throws Exception {
        long startTime = System.nanoTime();
        int n = number;


        List<Integer> factors = new ArrayList<>();

        while (n % 2 == 0) {//FACCIO PRIMA TUTTE LE DIVISIONI DEI NUMERI PARI POI QUELLI DISPARI
            factors.add(2);
            n /= 2;
        }

        // Fattori dispari
        for(int i = 3; i <= Math.sqrt(n); i += 2) {
            while(n % i == 0) {
                factors.add(i);
                n /= i;
            }
        }

// Se rimane un numero primo > 2
        if(n > 2) {
            factors.add(n);
        }



        long endTime = System.nanoTime();
        int durationDecimi = (int)((endTime - startTime) );
        factors.add(durationDecimi);
        return factors;
    }
}
