package Method;

import java.util.Scanner;

public class Swap_two_number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number a :");
        int a = sc.nextInt();
        System.out.println("enter the number b :");
        int b =  sc.nextInt();

        int temp =a;

        a=b;
        b=temp;
        temp=a;

        System.out.println("now value of a " +  a  + " and value of b: " + b);
    }
}
