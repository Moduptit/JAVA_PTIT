package file.J07045_Dangphong;
import java.util.*;
import java.io.*;
public class Room implements Comparable<Room> {
    String type, name;
    Integer gia;
    Double phi;
    public Room(Scanner sc){
        type = sc.next();
        name = sc.next();
        gia = sc.nextInt();
        phi = sc.nextDouble();
    }
    @Override
    public String toString(){
        return type + " " + name + " " + gia + " " + phi;
    }
    public int compareTo(Room o){
        return this.name.compareTo(o.name);
    }
}
