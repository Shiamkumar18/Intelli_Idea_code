package Arrays;

import java.util.Scanner;

public class Second_largest_element {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of array:");
        int n = sc.nextInt();

        int [] arr = new int[n];
        System.out.println("Enter the elements of array:");
        for (int i = 0; i < n; i++) {
            arr [i]= sc.nextInt();
        }
        System.out.println("your array is ");
        Display(arr);

        int largest= arr[0];
        for (int i = 0; i <n ; i++) {
                if (arr[i]>largest){
                    largest=arr[i];
            }
        }
        System.out.println("largest element is " +largest);


        int second_largest = arr[0];
            for (int j = 0; j < n; j++) {
                if (arr[j]>second_largest && arr[j]!=largest ){
                    second_largest=arr[j];
            }
        }
        System.out.println("Second largest element is " + second_largest);
    }






    public static void Display(int [] arr){
        for(int elm: arr){
            System.out.println(elm+" ");
        }
    }
}
