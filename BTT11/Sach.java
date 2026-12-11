package BTT11;

public abstract class Sach implements IThanhTien {
    protected String maSach;
    protected String nhaXuatBan;
    protected double donGia;
    protected int soLuong;

    public Sach(String maSach, String nhaXuatBan, double donGia, int soLuong) {
        this.maSach = maSach;
        this.nhaXuatBan = nhaXuatBan;
        this.donGia = donGia;
        this.soLuong = soLuong;
    }

    public String getMaSach() { return maSach; }
    public String getNhaXuatBan() { return nhaXuatBan; }
    public double getDonGia() { return donGia; }
    public int getSoLuong() { return soLuong; }

    public void setNhaXuatBan(String nhaXuatBan) { this.nhaXuatBan = nhaXuatBan; }
    public void setDonGia(double donGia) { this.donGia = donGia; }
    public void setSoLuong(int soLuong) { this.soLuong = soLuong; }

    public void xuat() {
        System.out.println("Mã: " + maSach + " | NXB: " + nhaXuatBan
            + " | Đơn giá: " + donGia + " | SL: " + soLuong
            + " | Thành tiền: " + tinhThanhTien());
    }
}