package file;

import java.io.*;
import java.util.*;

public class J07005_Sokhacnnhautrongfile2 {
    public static void main(String[] args) throws IOException {
        DataInputStream dis = new DataInputStream(new FileInputStream("src/DATA.in"));
        TreeMap<Integer, Integer> map = new TreeMap<>();
        while (dis.available() > 0) {
            int n = dis.readInt();
            map.put(n, map.getOrDefault(n, 0) + 1);
        }
        for (Integer key : map.keySet()) {
            System.out.println(key + " " + map.get(key));
        }
        dis.close();
    }
}