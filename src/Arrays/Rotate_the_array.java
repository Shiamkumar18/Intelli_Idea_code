package Arrays;

import java.util.Scanner;

public class Rotate_the_array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of array:");
        int n = sc.nextInt();


        int [] array = new int[n];
        System.out.println("enter the element of array:");
        for (int i = 0; i <n ; i++) {
            array[i]= sc.nextInt();
        }
        System.out.println("your Array is :");
        Display(array);
        System.out.println();

        System.out.println("Enter the value of d:");
        int d = sc.nextInt();
        rotate(array,d);

        System.out.println("your rotate Array is : ");
        Display(array);
        }

        public static void rotate (int [] arr, int d){
        int n = arr.length;
        d=d%n;
        reverse_array(arr, 0, d-1);
        reverse_array(arr, d, n-1);
        reverse_array(arr, 0, n-1);

        }


    public static void reverse_array(int []arr, int i , int j ){
        while (i<j){
            int temp = arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
    }


    public static void Display (int [] array){
        for (int elm:array){
            System.out.print(elm+" ");
        }
    }


    }


