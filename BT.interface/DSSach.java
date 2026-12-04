import java.util.ArrayList;

public class DSSach {
    private ArrayList<Sach> ds = new ArrayList<>();
    // Them sach
    public void themSach(Sach s) {
        ds.add(s);
        System.out.println("Them sach thanh cong!");
    }
    // Xoa sach theo ma
    public void xoaSach(String maSach) {
        for (int i = 0; i < ds.size(); i++) {
            if (ds.get(i).getMaSach().equals(maSach)) {
                ds.remove(i);
                System.out.println("Xoa sach thanh cong!");
                return;
            }
        }
        System.out.println("Khong tim thay sach!");
    }
    // Cap nhat sach
    public void capNhatSach(String maSach, double donGia, int soLuong) {
        for (int i = 0; i < ds.size(); i++) {
            if (ds.get(i).getMaSach().equals(maSach)) {
                ds.get(i).setDonGia(donGia);
                ds.get(i).setSoLuong(soLuong);
                System.out.println("Cap nhat thanh cong!");
                return;
            }
        }
        System.out.println("Khong tim thay sach!");
    }
    // Hien thi danh sach
    public void hienThi() {
        if (ds.isEmpty()) {
            System.out.println("Danh sach rong!");
            return;
        }

        for (int i = 0; i < ds.size(); i++) {
            System.out.println(ds.get(i));
        }
    }
    // Thong ke sach giao khoa
    public void thongKeSachGiaoKhoa() {
        int dem = 0;
        double tongTien = 0;

        for (int i = 0; i < ds.size(); i++) {
            if (ds.get(i) instanceof SachGiaoKhoa) {
                dem++;
                tongTien += ds.get(i).getThanhTien();
            }
        }

        System.out.println("So sach giao khoa: " + dem);
        System.out.println("Tong thanh tien: " + tongTien);
    }
    // Thong ke sach tham khao
    public void thongKeSachThamKhao() {
        int dem = 0;
        double tongTien = 0;

        for (int i = 0; i < ds.size(); i++) {
            if (ds.get(i) instanceof SachThamKhao) {
                dem++;
                tongTien += ds.get(i).getThanhTien();
            }
        }
        System.out.println("So sach tham khao: " + dem);
        System.out.println("Tong thanh tien: " + tongTien);
    }
}