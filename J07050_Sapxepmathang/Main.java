package file.J07050_Sapxepmathang;
import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("test/MATHANG.in"));
        int t = Integer.parseInt(sc.nextLine());
        ArrayList<MatHang> ls = new ArrayList<>();
        while(t -- > 0){
            ls.add(new MatHang(sc));
        }
        Collections.sort(ls);
        for(MatHang x : ls){
            System.out.println(x);
        }
        sc.close();
    }
}
