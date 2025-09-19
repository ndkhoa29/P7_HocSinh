package Class;

import java.util.Scanner;

public class HocSinh extends Nguoi {
    private String lop108;
    private String khoHoc108;
    private String kyHoc108;

    public HocSinh() {

    }

    public HocSinh(String hoTen108, String lop108, String khoaHoc108, String kyHoc108) {
        this.hoTen108 = hoTen108;
        this.lop108 = lop108;
        this.khoHoc108 = khoaHoc108;
        this.kyHoc108 = kyHoc108;
    }

    public void nhapThongTin(Scanner sc108) {
        super.nhapThongTin(sc108);

        System.out.print("\tNhap lop: ");
        lop108 = sc108.nextLine();

        System.out.print("\tNhap khoa hoc: ");
        khoHoc108 = sc108.nextLine();

        System.out.print("\tNhap ky hoc: ");
        kyHoc108 = sc108.nextLine();
    }

    public void hienThiThongTin() {
        super.hienThiThongTin();

        System.out.println("\tLop: " + lop108);
        System.out.println("\tKhoa hoc: " + khoHoc108);
        System.out.println("\tKy hoc: " + kyHoc108);
    }

    public String getLop() {
        return lop108;
    }
}