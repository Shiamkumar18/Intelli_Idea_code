package Method;

import java.util.Scanner;

public class Combination {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number n:");
        int n = sc.nextInt();
        System.out.println("enter the number r:");
        int r = sc.nextInt();

        int nFact = factorial(n);
        int rFact = factorial(r);
        int n_r_Fact = factorial(n-r);

        int Combination = nFact/(rFact*n_r_Fact);
        System.out.println(Combination);



    }



    public static int factorial(int x){
        int fact = 1;
        for (int i = 1; i <=x ; i++) {
            fact= fact*i;
        }

        return fact;
    }
}
