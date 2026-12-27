package file;

import java.io.*;
import java.util.*;

public class J07021_Chuanhoahotentrongfile {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("test/DATA.in"));
        while (true) {
            String tmp = sc.nextLine().trim();
            if (tmp.equals("END")) {
                break;
            }
            if (tmp.isEmpty()) {
                continue;
            }
            tmp = tmp.replaceAll("\\s+", " ").toLowerCase();
            String res = "";
            for (String x : tmp.split(" ")) {
                res += Character.toUpperCase(x.charAt(0)) + x.substring(1) + " ";
            }
            System.out.println(res.trim());

        }
    }
}
