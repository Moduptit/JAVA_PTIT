package file;
import java.util.*;
import java.io.*;

public class J07030_Capsonguyentotrongfile {
    private static boolean isPrime(int n){
        for(int i = 2; i <= Math.sqrt(n); i++){
            if (n % i == 0) return false;
        }
        return n > 1;
    }
    public static void main(String[] args) throws FileNotFoundException, IOException, ClassNotFoundException {
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("test/DATA1.in"));
        ArrayList<Integer> l1 = (ArrayList<Integer>) ois.readObject();
        ois = new ObjectInputStream(new FileInputStream("test/DATA2.in"));
        ArrayList<Integer> l2 = (ArrayList<Integer>) ois.readObject();
        
        
        TreeSet<Integer> set = new TreeSet<>();
            for(Integer x : l1) set.add(x);
            
        HashSet<Integer> hash = new HashSet<>();
            for(Integer x : l2) hash.add(x);
            
        for(Integer n : set){
           int m = 1000000 - n;
           if (!hash.contains(m) || n >= m || !isPrime(n) || !isPrime(m)){
               continue;
           }
            System.out.println(n + " " + m);
        }
        ois.close();
    }
}
