package Hashing;

import java.util.HashSet;

public class Two_Sum {
        static boolean twoSum(int[] arr, int target) {
            // code here
            HashSet<Integer> set = new HashSet<>();
            for (int elm : arr){
                int rem = target-elm;
                if (set.contains(rem)) return true;
                set.add(elm);
            }
            return false;
    }


    public static void main(String[] args){

        int[] arr = { 0, -1, 2, -3, 1 };
        int target = -2;

        if (twoSum(arr, target))
            System.out.println("true");
        else
            System.out.println("false");
    }
}
