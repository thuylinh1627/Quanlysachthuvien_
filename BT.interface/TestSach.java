import java.util.Scanner;
public class TestSach {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DSSach ds = new DSSach();

        int chon;

        do {
            System.out.println("\n===== QUAN LY SACH THU VIEN =====");
            System.out.println("1. Them sach giao khoa");
            System.out.println("2. Them sach tham khao");
            System.out.println("3. Xoa sach");
            System.out.println("4. Cap nhat sach");
            System.out.println("5. Hien thi danh sach");
            System.out.println("6. Thong ke sach giao khoa");
            System.out.println("7. Thong ke sach tham khao");
            System.out.println("0. Thoat");
            System.out.print("Nhap lua chon: ");

            chon = sc.nextInt();
            sc.nextLine();

            switch (chon) {
                case 1:
                case 2:
                    System.out.print("Nhap ma sach: ");
                    String ma = sc.nextLine();

                    System.out.print("Nhap ten sach: ");
                    String ten = sc.nextLine();

                    System.out.print("Nhap nha xuat ban: ");
                    String nxb = sc.nextLine();

                    System.out.print("Nhap don gia: ");
                    double gia = sc.nextDouble();

                    System.out.print("Nhap so luong: ");
                    int sl = sc.nextInt();
                    sc.nextLine();

                    if (chon == 1) {
                        ds.themSach(new Sachgiaokhoa(
                                ma, ten, nxb, gia, sl));
                    } else {
                        ds.themSach(new Sachthamkhao(
                                ma, ten, nxb, gia, sl));
                    }
                    break;

                case 3:
                    System.out.print("Nhap ma sach can xoa: ");
                    String maXoa = sc.nextLine();
                    ds.xoaSach(maXoa);
                    break;

                case 4:
                    System.out.print("Nhap ma sach can cap nhat: ");
                    String maCN = sc.nextLine();

                    System.out.print("Nhap don gia moi: ");
                    double giaMoi = sc.nextDouble();

                    System.out.print("Nhap so luong moi: ");
                    int slMoi = sc.nextInt();
                    sc.nextLine();

                    ds.capNhatSach(maCN, giaMoi, slMoi);
                    break;

                case 5:
                    ds.hienThi();
                    break;

                case 6:
                    ds.thongKeSachGiaoKhoa();
                    break;

                case 7:
                    ds.thongKeSachThamKhao();
                    break;

                case 0:
                    System.out.println("Ket thuc chuong trinh!");
                    break;

                default:
                    System.out.println("Lua chon khong hop le!");
            }

        } while (chon != 0);

        sc.close();
    }
}

