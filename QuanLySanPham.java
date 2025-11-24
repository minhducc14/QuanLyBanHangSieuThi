import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class QuanLySanPham {
    private List<SanPham> ds;

    public QuanLySanPham() {
        ds = DataStore.loadSanPham();
    }

    public List<SanPham> getDanhSach() {
        return ds;
    }

    public boolean themSanPham(SanPham sp) {
        if (timTheoMa(sp.getMaSP()).isPresent()) return false;
        ds.add(sp);
        DataStore.saveSanPham(ds);
        return true;
    }

    public boolean suaSanPham(String ma, SanPham updated) {
        Optional<SanPham> opt = timTheoMa(ma);
        if (!opt.isPresent()) return false;
        SanPham sp = opt.get();
        sp.setTenSP(updated.getTenSP());
        sp.setLoai(updated.getLoai());
        sp.setGiaNhap(updated.getGiaNhap());
        sp.setGiaBan(updated.getGiaBan());
        sp.setSoLuongTon(updated.getSoLuongTon());
        DataStore.saveSanPham(ds);
        return true;
    }

    public boolean xoaSanPham(String ma) {
        Optional<SanPham> opt = timTheoMa(ma);
        if (!opt.isPresent()) return false;
        ds.remove(opt.get());
        DataStore.saveSanPham(ds);
        return true;
    }

    public Optional<SanPham> timTheoMa(String ma) {
        return ds.stream().filter(s -> s.getMaSP().equalsIgnoreCase(ma)).findFirst();
    }

    public List<SanPham> timTheoTen(String ten) {
        return ds.stream().filter(s -> s.getTenSP().toLowerCase().contains(ten.toLowerCase())).collect(Collectors.toList());
    }

    public List<SanPham> topBanChay(int topN, List<HoaDon> hoadons) {
        // tính tổng số lượng bán cho mỗi mã SP dựa trên danh sách hoá đơn
        return hoadons.stream()
                .flatMap(hd -> hd.getDanhSach().stream())
                .collect(Collectors.groupingBy(ct -> ct.getMaSP(), Collectors.summingInt(ct -> ct.getSoLuong())))
                .entrySet().stream()
                .sorted((a,b) -> Integer.compare(b.getValue(), a.getValue()))
                .limit(topN)
                .map(entry -> timTheoMa(entry.getKey()).orElse(null))
                .filter(x -> x != null)
                .collect(Collectors.toList());
    }

    public void tangSoLuong(String ma, int soLuong) {
        timTheoMa(ma).ifPresent(s -> {
            s.setSoLuongTon(s.getSoLuongTon() + soLuong);
            DataStore.saveSanPham(ds);
        });
    }

    public boolean giamSoLuong(String ma, int soLuong) {
        Optional<SanPham> opt = timTheoMa(ma);
        if (!opt.isPresent()) return false;
        SanPham sp = opt.get();
        if (sp.getSoLuongTon() < soLuong) return false;
        sp.setSoLuongTon(sp.getSoLuongTon() - soLuong);
        DataStore.saveSanPham(ds);
        return true;
    }
}
