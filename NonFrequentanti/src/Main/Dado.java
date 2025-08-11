package Main;

import java.util.Random;

/**
 * Rappresenta un dado a 6 facce
 */
public class Dado {
    private static final int lati = 6;
    private Random random;

    public Dado(){
        this.random = new Random();
    }

    /**
     * simula il lancio del dado
     * @return numero casuale tra 1 e 6
     */
    public int lancia(){
        return random.nextInt(lati)+1;
    }
}
