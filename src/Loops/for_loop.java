package Loops;

import java.util.Scanner;

public class for_loop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Number");
        int n =sc.nextInt();


        for (int i = n; i <=10 ; i++) {
            System.out.println(n + "*" + i +"=" + (i*n) );
        }
    }
}
