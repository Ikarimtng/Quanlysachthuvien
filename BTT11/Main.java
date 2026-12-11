package BTT11;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static ArrayList<Sach> thuVien = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        thuVien.add(new SachGiaoKhoa("GK01", "Giáo Dục", 50000, 10, true));
        thuVien.add(new SachGiaoKhoa("GK02", "Kim Đồng", 40000, 5, false));
        thuVien.add(new SachThamKhao("TK01", "Trẻ", 80000, 3, 10000));

        int chon;
        do {
            System.out.println("\n===== QUẢN LÝ THƯ VIỆN =====");
            System.out.println("1. Thêm sách");
            System.out.println("2. Sửa sách");
            System.out.println("3. Xoá sách");
            System.out.println("4. Tìm kiếm sách");
            System.out.println("5. Xuất danh sách");
            System.out.println("6. Tính tổng tiền");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            chon = docSoNguyen();

            switch (chon) {
                case 1: themSach(); break;
                case 2: suaSach(); break;
                case 3: xoaSach(); break;
                case 4: timKiem(); break;
                case 5: xuatDanhSach(); break;
                case 6: System.out.println("Tổng tiền: " + tinhTongTien()); break;
                case 0: System.out.println("Tạm biệt!"); break;
                default: System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (chon != 0);
    }

    static int docSoNguyen() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Nhập số nguyên hợp lệ: ");
            }
        }
    }

    static double docSoThuc() {
        while (true) {
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Nhập số hợp lệ: ");
            }
        }
    }

    static Sach timTheoMa(String ma) {
        for (Sach s : thuVien) {
            if (s.getMaSach().equalsIgnoreCase(ma)) return s;
        }
        return null;
    }

    static void themSach() {
        System.out.print("Mã sách: ");
        String ma = sc.nextLine().trim();
        if (timTheoMa(ma) != null) {
            System.out.println("Mã sách đã tồn tại!");
            return;
        }
        System.out.print("Nhà xuất bản: ");
        String nxb = sc.nextLine().trim();
        System.out.print("Đơn giá: ");
        double donGia = docSoThuc();
        System.out.print("Số lượng: ");
        int soLuong = docSoNguyen();

        System.out.print("Loại sách (1: Giáo khoa, 2: Tham khảo): ");
        int loai = docSoNguyen();
        if (loai == 1) {
            System.out.print("Tình trạng (1: mới, 0: cũ): ");
            boolean moi = docSoNguyen() == 1;
            thuVien.add(new SachGiaoKhoa(ma, nxb, donGia, soLuong, moi));
        } else if (loai == 2) {
            System.out.print("Thuế: ");
            double thue = docSoThuc();
            thuVien.add(new SachThamKhao(ma, nxb, donGia, soLuong, thue));
        } else {
            System.out.println("Loại sách không hợp lệ!");
            return;
        }
        System.out.println("Đã thêm sách.");
    }

    static void suaSach() {
        System.out.print("Nhập mã sách cần sửa: ");
        Sach s = timTheoMa(sc.nextLine().trim());
        if (s == null) {
            System.out.println("Không tìm thấy sách!");
            return;
        }
        System.out.print("Nhà xuất bản mới: ");
        s.setNhaXuatBan(sc.nextLine().trim());
        System.out.print("Đơn giá mới: ");
        s.setDonGia(docSoThuc());
        System.out.print("Số lượng mới: ");
        s.setSoLuong(docSoNguyen());

        if (s instanceof SachGiaoKhoa) {
            System.out.print("Tình trạng mới (1: mới, 0: cũ): ");
            ((SachGiaoKhoa) s).setTinhTrangMoi(docSoNguyen() == 1);
        } else if (s instanceof SachThamKhao) {
            System.out.print("Thuế mới: ");
            ((SachThamKhao) s).setThue(docSoThuc());
        }
        System.out.println("Đã cập nhật.");
    }

    static void xoaSach() {
        System.out.print("Nhập mã sách cần xoá: ");
        Sach s = timTheoMa(sc.nextLine().trim());
        if (s == null) {
            System.out.println("Không tìm thấy sách!");
            return;
        }
        thuVien.remove(s);
        System.out.println("Đã xoá sách.");
    }

    static void timKiem() {
        System.out.print("Nhập mã sách hoặc nhà xuất bản cần tìm: ");
        String tuKhoa = sc.nextLine().trim().toLowerCase();
        boolean thay = false;
        for (Sach s : thuVien) {
            if (s.getMaSach().toLowerCase().contains(tuKhoa)
                    || s.getNhaXuatBan().toLowerCase().contains(tuKhoa)) {
                s.xuat();
                thay = true;
            }
        }
        if (!thay) System.out.println("Không tìm thấy kết quả.");
    }

    static void xuatDanhSach() {
        if (thuVien.isEmpty()) {
            System.out.println("Thư viện trống.");
            return;
        }
        for (Sach s : thuVien) s.xuat();
    }

    static double tinhTongTien() {
        double tong = 0;
        for (Sach s : thuVien) tong += s.tinhThanhTien();
        return tong;
    }
}
