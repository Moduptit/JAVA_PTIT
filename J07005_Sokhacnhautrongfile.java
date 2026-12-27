
package file;

import java.io.File;
import java.util.*;
import java.io.FileNotFoundException;

public class J07005_Sokhacnhautrongfile {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("src/DATA.in"));
        TreeMap<Integer,Integer> t = new TreeMap<>();
        while(sc.hasNext()){
            int key = sc.nextInt();
            t.put(key, t.getOrDefault(key, 0) + 1);
        }
        for (Integer key : t.keySet()){
            System.out.println(key + " " + t.get(key));
        }
    }
}
