package file.J07045_Dangphong;
import java.awt.BorderLayout;
import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("test/PHONG.in"));
        int t = Integer.parseInt(sc.nextLine());
        ArrayList<Room> ls = new ArrayList<>();
        while (t -- > 0 ){
            Room a = new Room(sc);
            ls.add(a);
        }
        Collections.sort(ls);
        for(Room x : ls){
            System.out.println(x);
        }        
        sc.close();
    }
}
