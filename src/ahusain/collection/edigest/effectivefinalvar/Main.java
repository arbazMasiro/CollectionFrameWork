package ahusain.collection.edigest.effectivefinalvar;
public class Main {

    public static long factorial(int n) {
        if (n == 0 || n == 1) return 1;
        return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        long startTime = System.currentTimeMillis();

        for (int i = 1; i < 10; i++) {
            int finalI = i;
            Thread thread = new Thread(
                    () -> {
                        long result = factorial(finalI);
                        System.out.println(result);
                    }
            );
            thread.start();
        }


        System.out.println("Total time: " + (System.currentTimeMillis() - startTime));
    }
}