package file;

import java.util.*;
import java.io.*;
import java.lang.*;

public class J07029_Songuyentolonnhattrongfile {

    private static boolean isPrime(int n) {
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return n > 1;
    }

    public static void main(String[] args) throws FileNotFoundException, IOException, ClassNotFoundException {
        ObjectInputStream dis = new ObjectInputStream(new FileInputStream("DATA.in"));
        
        ArrayList<Integer> lis = (ArrayList<Integer>) dis.readObject();
        TreeMap<Integer, Integer> map = new TreeMap<>(Collections.reverseOrder());
        for (Integer x : lis) {
            if (isPrime(x)) {
                map.put(x, map.getOrDefault(x, 0) + 1);
            }
        }
        int cnt = 10;
        for (Integer key : map.keySet()) {
            if (cnt-- > 0) {
                System.out.println(key + " " + map.get(key));
            }
        }
    }
}
