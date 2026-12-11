package BTT11;

public class SachGiaoKhoa extends Sach {
    private boolean tinhTrangMoi; // true: mới, false: cũ

    public SachGiaoKhoa(String maSach, String nhaXuatBan, double donGia,
                        int soLuong, boolean tinhTrangMoi) {
        super(maSach, nhaXuatBan, donGia, soLuong);
        this.tinhTrangMoi = tinhTrangMoi;
    }

    public void setTinhTrangMoi(boolean tinhTrangMoi) { this.tinhTrangMoi = tinhTrangMoi; }

    @Override
    public double tinhThanhTien() {
        return tinhTrangMoi ? soLuong * donGia : soLuong * donGia * 0.5;
    }
}