package Class;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Nguoi {
    protected String hoTen108;
    protected Date ngaySinh108;
    protected String queQuan108;

    public Nguoi() {

    }

    public Nguoi(String hoTen108, Date ngaySinh108, String queQuan108) {
        this.hoTen108 = hoTen108;
        this.ngaySinh108 = ngaySinh108;
        this.queQuan108 = queQuan108;
    }

    public void nhapThongTin(Scanner sc108) {
        System.out.print("\tNhap ho ten: ");
        hoTen108 = sc108.nextLine();

        System.out.print("\tNhap ngay sinh: ");
        String strDate108 = sc108.nextLine();
        ngaySinh108 = strToDate(strDate108);

        System.out.print("\tNhap que quan: ");
        queQuan108 = sc108.nextLine();
    }

    private Date strToDate(String strDate108) {
        Date date108 = null;

        SimpleDateFormat sdf108 = new SimpleDateFormat("dd-MM-yyyy");

        try {
            date108 = sdf108.parse(strDate108);
        } catch (ParseException e108) {
            System.out.println("Loi dinh dang ngay thang!");
        }

        return date108;
    }

    public void hienThiThongTin() {
        System.out.println("\tHo ten: " + hoTen108);
        System.out.println("\tNgay sinh: " + ngaySinh108);
        System.out.println("\tQue quan: " + queQuan108);
    }

    public String getQueQuan() {
        return queQuan108;
    }

    public Date getNgaySinh() {
        return ngaySinh108;
    }
}