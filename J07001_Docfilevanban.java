
package file;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class J07001_Docfilevanban {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("src/DATA.in"));
        while (sc.hasNextLine()){
            System.out.println(sc.nextLine());
        }
    }
}
