package Sorting;

import java.util.Arrays;
import java.util.Scanner;

public class Selection_Sort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ether the size of the array : ");
        int n =sc.nextInt();


        int [] arr = new int [n];
        System.out.println("enter the element of array: ");
        for (int i = 0; i <n ; i++) {
            arr[i]= sc.nextInt();
        }

        System.out.println("before applying the selection sort: ");
        Display(arr);


        for (int i = 0; i <arr.length ; i++) {
            int min = Integer.MAX_VALUE;
            int min_index=-1;
            for (int j = i; j < arr.length ; j++) {
                if(arr[j]<min){
                    min=arr[j];
                    min_index=j;
                }
            }


            int temp = arr[i];
            arr[i]=arr[min_index];
            arr[min_index]=temp;
        }
        System.out.println();
        Display(arr);



    }

    public static void Display (int [] arr){
        for (int elm : arr){
            System.out.println(elm+" ");
        }
    }
}
