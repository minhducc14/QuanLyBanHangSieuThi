import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class HoaDon implements Serializable {
    private String maHD;
    private LocalDate ngayLap;
    private String maKH; // có thể null nếu khách vãng lai
    private List<ChiTietHoaDon> danhSach;
    private double tongTien;

    public HoaDon(String maHD, LocalDate ngayLap, String maKH) {
        this.maHD = maHD;
        this.ngayLap = ngayLap;
        this.maKH = maKH;
        this.danhSach = new ArrayList<>();
        this.tongTien = 0.0;
    }

    public void themChiTiet(ChiTietHoaDon ct) {
        danhSach.add(ct);
        tongTien += ct.getThanhTien();
    }

    public String getMaHD() { return maHD; }
    public LocalDate getNgayLap() { return ngayLap; }
    public String getMaKH() { return maKH; }
    public List<ChiTietHoaDon> getDanhSach() { return danhSach; }
    public double getTongTien() { return tongTien; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("HĐ: ").append(maHD).append(" | Ngày: ").append(ngayLap).append(" | KH: ").append(maKH).append("\n");
        for (ChiTietHoaDon ct : danhSach) {
            sb.append("   ").append(ct.toString()).append("\n");
        }
        sb.append(String.format("Tổng tiền: %.2f", tongTien));
        return sb.toString();
    }
}
