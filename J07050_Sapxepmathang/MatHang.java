
package file.J07050_Sapxepmathang;
import java.util.*;
import java.io.*;

public class MatHang implements Comparable<MatHang>{
    String ma, ten, nhom;
    Float mua, ban, loi;
    private static int dem;
    public MatHang(Scanner sc){
        ma = String.format("MH%02d", ++dem);
        ten = sc.nextLine();
        nhom = sc.nextLine();
        mua = Float.parseFloat(sc.nextLine());
        ban = Float.parseFloat(sc.nextLine());
        
        loi = ban - mua;
    }   
    @Override
    public String toString(){
        return ma + " " + ten + " " + nhom + " " + String.format("%.2f",loi);
    }
    public int compareTo(MatHang o){
        return o.loi.compareTo(this.loi);
    }
}
