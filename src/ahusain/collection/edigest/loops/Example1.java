package ahusain.collection.edigest.loops;

import java.io.IOException;
import java.util.Scanner;

public class Example1 {
    public static void main(String[] args) throws IOException {
        /*
         * */
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Your Decimal Number : ");
        int read = sc.nextInt();
        System.out.println("Binary Number : " + decimalToBinary(read));


        String str = "Hello World";
        int vowelCount = 0;
        char[] charArray = str.toCharArray();
        for (char c : charArray) {
            if (isVowel(c)) {
                vowelCount++;
            }
        }
        System.out.println("Vowel Count : " + vowelCount);
    }

    public static boolean isVowel(char c) {
        c = Character.toLowerCase(c);
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
    }

    //678
    private static int decimalToBinary(int decimal) {
        int binaryNum = 0;
        int place = 1;

        while (decimal > 0) {
            int reminder = decimal % 2;
            decimal = decimal / 2;
            binaryNum += place * reminder;
            place *= 10;
        }
        return binaryNum;
    }


}
