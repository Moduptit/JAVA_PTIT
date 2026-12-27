package file.J07048_Danhsachsanpham_2;
import java.util.*;
import java.io.*;

public class SanPham implements Comparable<SanPham> {
    String ma, ten;
    Integer gia, time;
    public SanPham(Scanner sc){
        ma = sc.nextLine();
        ten = sc.nextLine();
        gia = Integer.parseInt(sc.nextLine());
        time = Integer.parseInt(sc.nextLine());
    }
    @Override
    public String toString(){
        return ma + " " + ten + " " + gia + " " + time;

    }
    public int compareTo(SanPham o){
        if(this.gia == o.gia) {
            return this.ma.compareTo(o.ma);
        }
        return Integer.compare(o.gia, this.gia);
    }
}
