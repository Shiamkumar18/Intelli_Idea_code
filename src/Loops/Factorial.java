package Loops;

import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number:");
        int num = sc.nextInt();


        long fact =1;

        int i =1;
        while (i<=num){
            fact*=i;
            i++;
        }
        System.out.println("Factorial of your number is : " + fact);
    }
}
