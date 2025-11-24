import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class QuanLyHoaDon {
    private List<HoaDon> ds;
    private QuanLySanPham qlSP;

    public QuanLyHoaDon(QuanLySanPham qlSP) {
        this.qlSP = qlSP;
        ds = DataStore.loadHoaDon();
    }

    public List<HoaDon> getDanhSach() { return ds; }

    public boolean taoHoaDon(HoaDon hd) {
        if (timTheoMa(hd.getMaHD()).isPresent()) return false;
        // kiểm tra tồn kho trước khi thêm
        for (ChiTietHoaDon ct : hd.getDanhSach()) {
            Optional<SanPham> spOpt = qlSP.timTheoMa(ct.getMaSP());
            if (!spOpt.isPresent() || spOpt.get().getSoLuongTon() < ct.getSoLuong()) {
                System.err.println("Không đủ tồn cho sản phẩm: " + ct.getMaSP());
                return false;
            }
        }
        for (ChiTietHoaDon ct : hd.getDanhSach()) {
            qlSP.giamSoLuong(ct.getMaSP(), ct.getSoLuong());
        }
        ds.add(hd);
        DataStore.saveHoaDon(ds);
        return true;
    }

    public Optional<HoaDon> timTheoMa(String ma) {
        return ds.stream().filter(h -> h.getMaHD().equalsIgnoreCase(ma)).findFirst();
    }

    public List<HoaDon> timTheoNgay(LocalDate from, LocalDate to) {
        List<HoaDon> res = new ArrayList<>();
        for (HoaDon h : ds) {
            if ((h.getNgayLap().isEqual(from) || h.getNgayLap().isAfter(from)) &&
                (h.getNgayLap().isEqual(to) || h.getNgayLap().isBefore(to))) {
                res.add(h);
            }
        }
        return res;
    }

    public double doanhThuTrongKhoang(LocalDate from, LocalDate to) {
        return timTheoNgay(from, to).stream().mapToDouble(HoaDon::getTongTien).sum();
    }
}
