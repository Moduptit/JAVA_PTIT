package file.J07048_Danhsachsanpham_2;
import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner (new File("test/SANPHAM.in"));
        int t = Integer.parseInt(sc.nextLine());
        ArrayList<SanPham> ls = new ArrayList<>();
        while (t -- > 0){
            ls.add(new SanPham(sc));
        }
        Collections.sort(ls);
        for(SanPham x : ls){
            System.out.println(x);
        }
        sc.close();
    }
}
