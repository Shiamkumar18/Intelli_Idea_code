package Arraylist;

import java.util.ArrayList;

public class Basic_of_ArrayList {
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(21);
        arr.add(22);
        arr.add(74);
        arr.add(56);

        System.out.println(arr.get(2));

        arr.set(2,56);
        System.out.println(arr.get(2));
        System.out.println(arr);

        for(int elm :arr){
            System.out.print(elm+" ");
        }

        System.out.println();

        int n = arr.size();
        for (int i = 0; i <n ; i++) {
            System.out.print(arr.get(i)+" ");
        }


    }
}
