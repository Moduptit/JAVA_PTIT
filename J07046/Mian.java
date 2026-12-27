package file.J07046;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Mian {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("test/KHACH.in"));
        int t = Integer.parseInt(sc.nextLine());
        ArrayList<Khach> ls = new ArrayList<>();
        while(t -- > 0){
            ls.add(new Khach(sc));
        }
        Collections.sort(ls);
        for(Khach x : ls){
            System.out.println(x);
        }
        sc.close();
    }
}
