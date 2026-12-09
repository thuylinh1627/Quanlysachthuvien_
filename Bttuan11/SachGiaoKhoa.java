package Bttuan11;
public class SachGiaoKhoa extends Sach {
    private String tinhTrang;

    public SachGiaoKhoa(String maSach, String tenSach,
            String tacGia, double donGia, int soLuong,
            String tinhTrang) {

        super(maSach, tenSach, tacGia, donGia, soLuong);
        this.tinhTrang = tinhTrang;
    }

    @Override
    public void hienThi() {
        super.hienThi();
        System.out.println("Tinh trang: " + tinhTrang);
    }
}