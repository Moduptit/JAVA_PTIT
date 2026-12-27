package file.J07046;

import java.io.*;
import java.time.Duration;
import java.util.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Khach implements Comparable<Khach> {

    String ma, ten, phong;
    LocalDate den, di;
    private static int dem;
    private long amount;

    public Khach(Scanner sc) {
        ma = String.format("KH%02d", ++dem);
        ten = sc.nextLine();
        phong = sc.nextLine();
        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        den = LocalDate.parse(sc.nextLine(), f);
        di = LocalDate.parse(sc.nextLine(), f);
        amount = Duration.between(den.atStartOfDay(), di.atStartOfDay()).toDays();
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + phong + " " + amount;
    }

    public int compareTo(Khach o) {
        return Long.compare(o.amount, this.amount);
    }
}
