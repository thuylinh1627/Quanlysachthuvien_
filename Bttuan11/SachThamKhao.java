package Bttuan11;
public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao(String maSach, String tenSach,
            String tacGia, double donGia, int soLuong,
            double thue) {

        super(maSach, tenSach, tacGia, donGia, soLuong);
        this.thue = thue;
    }

    @Override
    public double tinhTien() {
        return donGia * soLuong + thue;
    }

    @Override
    public void hienThi() {
        super.hienThi();
        System.out.println("Thue: " + thue);
    }
}