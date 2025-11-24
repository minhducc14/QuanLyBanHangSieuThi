import java.io.Serializable;

public class SanPham implements Serializable {
    private String maSP;
    private String tenSP;
    private String loai;
    private double giaNhap;
    private double giaBan;
    private int soLuongTon;

    public SanPham(String maSP, String tenSP, String loai, double giaNhap, double giaBan, int soLuongTon) {
        this.maSP = maSP;
        this.tenSP = tenSP;
        this.loai = loai;
        this.giaNhap = giaNhap;
        this.giaBan = giaBan;
        this.soLuongTon = soLuongTon;
    }

    public String getMaSP() { return maSP; }
    public void setMaSP(String maSP) { this.maSP = maSP; }

    public String getTenSP() { return tenSP; }
    public void setTenSP(String tenSP) { this.tenSP = tenSP; }

    public String getLoai() { return loai; }
    public void setLoai(String loai) { this.loai = loai; }

    public double getGiaNhap() { return giaNhap; }
    public void setGiaNhap(double giaNhap) { this.giaNhap = giaNhap; }

    public double getGiaBan() { return giaBan; }
    public void setGiaBan(double giaBan) { this.giaBan = giaBan; }

    public int getSoLuongTon() { return soLuongTon; }
    public void setSoLuongTon(int soLuongTon) { this.soLuongTon = soLuongTon; }

    @Override
    public String toString() {
        return String.format("%s | %s | Loại:%s | Giá bán:%.2f | Tồn: %d", maSP, tenSP, loai, giaBan, soLuongTon);
    }
}
