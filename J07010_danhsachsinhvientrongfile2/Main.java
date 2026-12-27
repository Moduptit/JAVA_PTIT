package file.J07010_danhsachsinhvientrongfile2;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("SINHVIEN.in"));
        int t = Integer.parseInt(sc.nextLine());
        ArrayList<SinhVien> ls = new ArrayList<>();
        for(int i = 1; i <= t; i++){
            SinhVien a = new SinhVien(sc);
            ls.add(a);
        }
        for(SinhVien x : ls){
            System.out.println(x);
        }
    }
}