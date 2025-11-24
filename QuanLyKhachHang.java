import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class QuanLyKhachHang {
    private List<KhachHang> ds;

    public QuanLyKhachHang() {
        ds = DataStore.loadKhachHang();
    }

    public List<KhachHang> getDanhSach() { return ds; }

    public boolean themKhachHang(KhachHang kh) {
        if (timTheoMa(kh.getMaKH()).isPresent()) return false;
        ds.add(kh);
        DataStore.saveKhachHang(ds);
        return true;
    }

    public boolean suaKhachHang(String ma, KhachHang updated) {
        Optional<KhachHang> opt = timTheoMa(ma);
        if (!opt.isPresent()) return false;
        KhachHang kh = opt.get();
        kh.setHoTen(updated.getHoTen());
        kh.setDienThoai(updated.getDienThoai());
        kh.setEmail(updated.getEmail());
        kh.setHang(updated.getHang());
        DataStore.saveKhachHang(ds);
        return true;
    }

    public boolean xoaKhachHang(String ma) {
        Optional<KhachHang> opt = timTheoMa(ma);
        if (!opt.isPresent()) return false;
        ds.remove(opt.get());
        DataStore.saveKhachHang(ds);
        return true;
    }

    public Optional<KhachHang> timTheoMa(String ma) {
        return ds.stream().filter(k -> k.getMaKH().equalsIgnoreCase(ma)).findFirst();
    }

    public List<KhachHang> timTheoTen(String ten) {
        return ds.stream().filter(k -> k.getHoTen().toLowerCase().contains(ten.toLowerCase())).collect(Collectors.toList());
    }
}
