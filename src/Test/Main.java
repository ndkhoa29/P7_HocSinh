package Test;

import java.util.Scanner;

import Class.QLHS;

public class Main {

    public static void main(String[] args108) {
        Scanner sc108=new Scanner(System.in);

        QLHS list108=new QLHS();

        list108.nhapDanhSachHS(sc108);

        System.out.print("Nhung hoc sinh sinh nam 1985 va que Thai Nguyen la:");
        list108.timKiemThongTin(1985, "Thai Nguyen");

        System.out.println("Nhung hoc sinh hoc lop 10A1 la:");
        list108.timKiemThongTin("10A1");

        sc108.close();
    }

}