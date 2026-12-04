public class Sachgiaokhoa extends Sach {
    public Sachgiaokhoa(String maSach, String tenSach,
                        String nhaXuatBan, double donGia, int soLuong) {
        super(maSach, tenSach, nhaXuatBan, donGia, soLuong);
    }
    @Override
    public void tinhThanhTien() {
        thanhTien = donGia * soLuong;
    }
    @Override
    public String toString() {
        return "SACH GIAO KHOA: " + super.toString();
    }
}