package ahusain.collection.edigest.effectivefinalvar;

public class RaceConditionDemo {

    public static void main(String[] args) throws InterruptedException {

        System.out.println("=== WITHOUT finalI (simulated) ===");

        // Simulate what would happen if lambda captured i directly
        // We use int[] to trick compiler (array is final, content is not)
        int[] sharedI = new int[1];

        Thread[] threads = new Thread[9];

        for (int i = 1; i < 10; i++) {
            sharedI[0] = i; // simulates capturing i directly

            int copy = sharedI[0]; // just to create thread, not used in lambda

            threads[i - 1] = new Thread(() -> {
                // reads sharedI[0] LATE — loop already finished by now
                System.out.println("Thread sees i = " + sharedI[0]);
            });
        }

        // Loop finishes FIRST, THEN threads start running
        System.out.println("Loop finished! i is now = " + sharedI[0]);
        for (Thread thread : threads){

        System.out.println(String.format("NOW starting thread { %s }...\n", thread));
        }

        for (Thread t : threads) {
            t.start();
        }

        for (Thread t : threads) {
            t.join();
        }
    }
}