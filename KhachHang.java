import java.io.Serializable;

public class KhachHang implements Serializable {
    private String maKH;
    private String hoTen;
    private String dienThoai;
    private String email;
    private String hang; // Silver, Gold, Platinum

    public KhachHang(String maKH, String hoTen, String dienThoai, String email, String hang) {
        this.maKH = maKH;
        this.hoTen = hoTen;
        this.dienThoai = dienThoai;
        this.email = email;
        this.hang = hang;
    }

    public String getMaKH() { return maKH; }
    public void setMaKH(String maKH) { this.maKH = maKH; }

    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }

    public String getDienThoai() { return dienThoai; }
    public void setDienThoai(String dienThoai) { this.dienThoai = dienThoai; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getHang() { return hang; }
    public void setHang(String hang) { this.hang = hang; }

    @Override
    public String toString() {
        return String.format("%s | %s | %s | %s | Hạng:%s", maKH, hoTen, dienThoai, email, hang);
    }
}
