package Bttuan11;
public class MainSach {
    public static void main(String[] args) {

        Sach[] dsSach = new Sach[4];

        dsSach[0] = new SachGiaoKhoa(
            "SGK01", "Toan 10", "Ha Van Huy",
            50000, 10, "Moi"
        );

        dsSach[1] = new SachGiaoKhoa(
            "SGK02", "Van 10", "Kim Dong",
            45000, 5, "Cu"
        );

        dsSach[2] = new SachThamKhao(
            "STK01", "Lap trinh Java", "Nguyen Tan Thuan",
            100000, 3, 20000
        );

        dsSach[3] = new SachThamKhao(
            "STK02", "Co so du lieu", "Hoang Thi My Le",
            80000, 2, 15000
        );

        double tongTien = 0;

        System.out.println("===== DANH SACH CAC LOAI SACH =====");

        for (int i = 0; i < dsSach.length; i++) {
            System.out.println("\nSach thu " + (i + 1));
            dsSach[i].hienThi();

            tongTien += dsSach[i].tinhTien();
        }

        System.out.println("\n===== TONG TIEN TAT CA SACH =====");
        System.out.println("Tong tien: " + tongTien + " VND");
    }
}