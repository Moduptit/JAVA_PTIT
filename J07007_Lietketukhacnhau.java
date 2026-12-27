
package file;
import java.io.*;
import java.util.*;
public class J07007_Lietketukhacnhau {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("src/VANBAN.in"));
        TreeSet<String> set = new TreeSet<>();
        while(sc.hasNext()){
            set.add(sc.next().toLowerCase());
        }
        for(String e : set){
            System.out.println(e);
        }
        sc.close();
    }
}
