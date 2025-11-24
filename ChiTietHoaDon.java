import java.io.Serializable;

public class ChiTietHoaDon implements Serializable {
    private String maSP;
    private String tenSP;
    private int soLuong;
    private double donGia;
    private double thanhTien;

    public ChiTietHoaDon(String maSP, String tenSP, int soLuong, double donGia) {
        this.maSP = maSP;
        this.tenSP = tenSP;
        this.soLuong = soLuong;
        this.donGia = donGia;
        this.thanhTien = soLuong * donGia;
    }

    public String getMaSP() { return maSP; }
    public int getSoLuong() { return soLuong; }
    public double getDonGia() { return donGia; }
    public double getThanhTien() { return thanhTien; }

    @Override
    public String toString() {
        return String.format("%s | %s | SL:%d | ĐG:%.2f | TT:%.2f", maSP, tenSP, soLuong, donGia, thanhTien);
    }
}
