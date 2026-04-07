package ahusain.collection.edigest.loops;

public class Main{
    public static void main(String[] args) {
        /*
         * 1
         * 100
         * 1000
         * 10000
         * 100000
         * 1000000
         * 10000000
         *
         * */
        for (int i = 1, j = 1; j <= 7; i = i * 10, j = j + 1){
            System.out.println(i);
        }
    }
}
