
package file.J07010_danhsachsinhvientrongfile2;

import java.util.Scanner;

public class SinhVien {
    String ma, ten, lop, ns;
    Float GPA;
    private static int dem = 0;
    public SinhVien(Scanner sc){
        ma = String.format("B20DCCN%03d", ++dem);
        ten = chuanHoaTen(sc.nextLine());
        lop = sc.nextLine();
        ns = chuanHoaNS(sc.nextLine());
        GPA = Float.parseFloat(sc.nextLine());
    }
    public String chuanHoaTen(String s){
        s = s.trim().replaceAll("\\s+", " ").toLowerCase();
        String res = "";
        for(String x : s.split(" ")){
            res += Character.toUpperCase(x.charAt(0))+ x.substring(1)+ " ";
        }
        return res.trim();
    }
    public String chuanHoaNS(String s){
        String[] a = s.trim().split("/");
        return String.format("%02d/%02d/%s", Integer.parseInt(a[0]),Integer.parseInt(a[1]), a[2]);
    }
    @Override
    public String toString(){
        return ma + " " + ten + " " + lop + " "  + ns + " " + String.format("%.2f", GPA);
    }
}