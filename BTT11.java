import java.util.ArrayList;
public class BTT11 {
    public static void main(String[] args) {
        ArrayList<Sach> thuVien = new ArrayList<>();
        thuVien.add(new SachGiaoKhoa("GK01", "Giáo Dục", 50000, 10, true));
        thuVien.add(new SachGiaoKhoa("GK02", "Kim Đồng", 40000, 5, false));
        thuVien.add(new SachThamKhao("TK01", "Trẻ", 80000, 3, 10000));

        double tongTien = 0;
        for (Sach s : thuVien) {
            s.xuat();
            tongTien += s.tinhThanhTien(); // đa hình
        }
        System.out.println("Tổng tiền: " + tongTien);
    }
}
