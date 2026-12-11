package BTT11;

public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao(String maSach, String nhaXuatBan, double donGia,
                        int soLuong, double thue) {
        super(maSach, nhaXuatBan, donGia, soLuong);
        this.thue = thue;
    }

    public void setThue(double thue) { this.thue = thue; }

    @Override
    public double tinhThanhTien() {
        return soLuong * donGia + thue;
    }
}
