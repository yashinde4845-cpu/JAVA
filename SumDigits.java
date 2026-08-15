Java program that reads an integer between 0 and 1000 and adds all the digits in the integer.

package javaprograms;

import java.util.Scanner;

public class SumDigits {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an integer between 0 and 1000: ");
        int num = sc.nextInt();

        int sum = 0;

        while (num > 0) {
            sum = sum + (num % 10);
            num = num / 10;
        }

        System.out.println("Sum of digits = " + sum);

        sc.close();
    }
}