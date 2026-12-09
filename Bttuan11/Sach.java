package Bttuan11;
public class Sach {
    protected String maSach;
    protected String tenSach;
    protected String tacGia;
    protected double donGia;
    protected int soLuong;

    public Sach(String maSach, String tenSach, String tacGia,
                double donGia, int soLuong) {
        this.maSach = maSach;
        this.tenSach = tenSach;
        this.tacGia = tacGia;
        this.donGia = donGia;
        this.soLuong = soLuong;
    }

    public double tinhTien() {
        return donGia * soLuong;
    }

    public void hienThi() {
        System.out.println("Ma sach: " + maSach);
        System.out.println("Ten sach: " + tenSach);
        System.out.println("Tac gia: " + tacGia);
        System.out.println("Don gia: " + donGia);
        System.out.println("So luong: " + soLuong);
        System.out.println("Thanh tien: " + tinhTien());
    }
}