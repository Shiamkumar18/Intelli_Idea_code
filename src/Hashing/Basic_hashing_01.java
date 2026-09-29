package Hashing;

import java.util.HashSet;

public class Basic_hashing_01 {
    public static void main(String[] args) {
        // collection framework

        HashSet<Integer> set = new HashSet<>();


        set.add(1);
        set.add(2);
        set.add(3);

        System.out.println(set.size());
        System.out.println(set.contains(2)+" "+set.contains(9));
    }
}
