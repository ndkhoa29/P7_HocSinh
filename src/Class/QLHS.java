package Class;

import java.util.ArrayList;
import java.util.Scanner;

public class QLHS {
    private ArrayList<HocSinh> dshs108;

    public QLHS() {
        dshs108 = new ArrayList<HocSinh>(10);
    }

    public void themHS(HocSinh hs108) {
        dshs108.add(hs108);
    }

    public void nhapDanhSachHS(Scanner sc108) {
        HocSinh hs108;

        System.out.print("Nhap vao so luong hoc sinh: ");
        int n108 = sc108.nextInt();

        System.out.println("Nhap thong tin cho hoc sinh trong danh sach:");
        for (int i108 = 0; i108 < n108; i108++) {
            System.out.println("\tHoc sinh thu " + (i108 + 1) + " la:");

            hs108 = new HocSinh();
            hs108.nhapThongTin(sc108);

            themHS(hs108);
        }
    }

    public void hienThiDanhSach() {
        int n108 = dshs108.size();
        for (int i108 = 0; i108 < n108; i108++) {
            System.out.println("\tHoc sinh thu " + (i108 + 1) + " la:");
            dshs108.get(i108).hienThiThongTin();
        }
    }

    public void timKiemThongTin(int nam108, String que108) {
        for (HocSinh hs108 : dshs108) {
            if ((hs108.getNgaySinh().getYear() + 1900 == nam108) && (que108.equals(hs108.getQueQuan()))) {
                hs108.hienThiThongTin();
            }
        }
    }

    public void timKiemThongTin(String lop108) {
        for (HocSinh hs108 : dshs108) {
            if (lop108.equals(hs108.getLop())) {
                hs108.hienThiThongTin();
            }
        }
    }
}