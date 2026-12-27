
package file;
import java.util.*;
import java.io.*;

public class J07022_Loaibosonguyen {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("test/DATA.in"));
        ArrayList<String> ls = new ArrayList<>();
        while(sc.hasNext()){
            String n = sc.next();
            try{
                Integer.parseInt(n);
            }catch(Exception e){
                ls.add(n);
            }
        }
        Collections.sort(ls);
        for(String x : ls){
                System.out.print(x + " ");
            }
    }
}
