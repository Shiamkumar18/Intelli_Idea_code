package Sorting;

import java.util.Scanner;

public class Bubble_Sort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array");
        int n = sc.nextInt();

        int [] arr = new int[n];
        System.out.println("Enter the element of the array");
        for (int i=0; i<n; i++){
            arr[i]= sc.nextInt();
        }
        System.out.println("before applying the bubble sort:");
        Display(arr);

//        for (int j = 0; j <arr.length ; j++) {
//            for (int k = j+1; k < arr.length; k++) {
//                if (arr[j]>arr[k]){
//                    int temp = arr[j];
//                    arr[j]=arr[k];
//                    arr[k]=temp;
//                }
//            }
//        }
        int j=0;
        int k=arr.length-1;
        while(j<k){
            if (arr[j]>arr[k]){
                int temp = arr[j];
                arr[j]=arr[k];
                arr[k]=temp;
            }
            j++;
            k--;
        }
        System.out.println();
        System.out.println("after applying the bubble sort :");
        Display(arr);
    }


    public static void Display(int[] arr){
        for(int elm : arr){
            System.out.print(elm+" ");
        }

    }
}
