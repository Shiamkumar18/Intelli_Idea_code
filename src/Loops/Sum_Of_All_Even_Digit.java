package Loops;

import java.util.Scanner;

public class Sum_Of_All_Even_Digit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number :");
        int num = sc.nextInt();


        int sum =0;

        while (num!=0){
            int LastDigit = num%10;
            if (LastDigit%2==0){
                sum+=LastDigit;
            }
            num/=10;
        }
        System.out.println("sum of all even number is: " + sum);
    }
}
