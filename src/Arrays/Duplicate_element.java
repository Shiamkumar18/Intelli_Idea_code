package Arrays;

import java.util.Scanner;

public class Duplicate_element {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//             System.out.println("enter the number");
//        int n = sc.nextInt();

        int[] arr= {3,3,3,3,3};
        int n = arr.length;

        int ExpectedSumOfArray = n*(n-1)/2;

        int SumOfArray = 0;
        for (int i = 0; i < n; i++) {
            SumOfArray+=arr[i];
        }
        System.out.println();
        System.out.println("duplicate element is "+(SumOfArray-ExpectedSumOfArray));

//        int[] arr= {5,1,3,4,2,4,3};
//        int n = arr.length;
//
//        boolean [] flag = new boolean [n+1];
//        for (int i = 0; i < n; i++) {
//            int ele = arr[i];
//            if(flag[ele]==true){
//                System.out.println("duplicate element is "+ele);
//            }else {
//                flag[ele]=true;
//            }
//
//        }
    }
}
