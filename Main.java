import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static QuanLySanPham qlSP = new QuanLySanPham();
    private static QuanLyKhachHang qlKH = new QuanLyKhachHang();
    private static QuanLyHoaDon qlHD = new QuanLyHoaDon(qlSP);
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            showMainMenu();
            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1": menuQuanLySanPham(); break;
                case "2": menuQuanLyKhachHang(); break;
                case "3": menuHoaDon(); break;
                case "4": menuThongKe(); break;
                case "0": running = false; System.out.println("Thoát chương trình. Lưu dữ liệu..."); break;
                default: System.out.println("Lựa chọn không hợp lệ.");
            }
        }
        sc.close();
    }

    private static void showMainMenu() {
        System.out.println("\n=== Quản lý bán hàng siêu thị ===");
        System.out.println("1. Quản lý sản phẩm");
        System.out.println("2. Quản lý khách hàng");
        System.out.println("3. Quản lý hóa đơn (bán hàng)");
        System.out.println("4. Thống kê / báo cáo");
        System.out.println("0. Thoát");
        System.out.print("Chọn: ");
    }

    // ========== SẢN PHẨM ==========
    private static void menuQuanLySanPham() {
        while (true) {
            System.out.println("\n--- QUẢN LÝ SẢN PHẨM ---");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Sửa sản phẩm");
            System.out.println("3. Xóa sản phẩm");
            System.out.println("4. Danh sách sản phẩm");
            System.out.println("5. Tìm theo mã/tên");
            System.out.println("0. Quay lại");
            System.out.print("Chọn: ");
            String c = sc.nextLine().trim();
            if (c.equals("0")) break;
            switch (c) {
                case "1": themSP(); break;
                case "2": suaSP(); break;
                case "3": xoaSP(); break;
                case "4": dsSP(); break;
                case "5": timSP(); break;
                default: System.out.println("Không hợp lệ.");
            }
        }
    }
// Thêm sản phẩm
    private static void themSP() {
        System.out.print("Mã SP: "); String ma = sc.nextLine().trim();
        System.out.print("Tên SP: "); String ten = sc.nextLine().trim();
        System.out.print("Loại: "); String loai = sc.nextLine().trim();
        System.out.print("Giá nhập: "); double gn = Double.parseDouble(sc.nextLine());
        System.out.print("Giá bán: "); double gb = Double.parseDouble(sc.nextLine());
        System.out.print("Số lượng tồn: "); int sl = Integer.parseInt(sc.nextLine());
        SanPham sp = new SanPham(ma, ten, loai, gn, gb, sl);
        if (qlSP.themSanPham(sp)) System.out.println("Thêm thành công.");
        else System.out.println("Mã đã tồn tại.");
    }

    private static void suaSP() {
        System.out.print("Nhập mã SP cần sửa: "); String ma = sc.nextLine().trim();
        if (!qlSP.timTheoMa(ma).isPresent()) { System.out.println("Không tìm thấy."); return; }
        System.out.print("Tên mới: "); String ten = sc.nextLine().trim();
        System.out.print("Loại mới: "); String loai = sc.nextLine().trim();
        System.out.print("Giá nhập mới: "); double gn = Double.parseDouble(sc.nextLine());
        System.out.print("Giá bán mới: "); double gb = Double.parseDouble(sc.nextLine());
        System.out.print("Số lượng tồn mới: "); int sl = Integer.parseInt(sc.nextLine());
        SanPham sp = new SanPham(ma, ten, loai, gn, gb, sl);
        if (qlSP.suaSanPham(ma, sp)) System.out.println("Sửa thành công.");
        else System.out.println("Sửa thất bại.");
    }

    private static void xoaSP() {
        System.out.print("Nhập mã SP cần xóa: "); String ma = sc.nextLine().trim();
        if (qlSP.xoaSanPham(ma)) System.out.println("Xóa thành công.");
        else System.out.println("Xóa thất bại hoặc không tìm thấy.");
    }

    private static void dsSP() {
        System.out.println("\n--- DANH SÁCH SẢN PHẨM ---");
        for (SanPham sp : qlSP.getDanhSach()) System.out.println(sp);
    }

    private static void timSP() {
        System.out.print("Tìm theo (1) mã (2) tên: ");
        String c = sc.nextLine().trim();
        if (c.equals("1")) {
            System.out.print("Nhập mã: ");
            qlSP.timTheoMa(sc.nextLine().trim()).ifPresentOrElse(
                    s -> System.out.println(s),
                    () -> System.out.println("Không tìm thấy")
            );
        } else {
            System.out.print("Nhập tên (hoặc 1 phần): ");
            List<SanPham> ds = qlSP.timTheoTen(sc.nextLine().trim());
            if (ds.isEmpty()) System.out.println("Không tìm thấy.");
            else ds.forEach(System.out::println);
        }
    }

    // ========== KHÁCH HÀNG ==========
    private static void menuQuanLyKhachHang() {
        while (true) {
            System.out.println("\n--- QUẢN LÝ KHÁCH HÀNG ---");
            System.out.println("1. Thêm khách hàng");
            System.out.println("2. Sửa khách hàng");
            System.out.println("3. Xóa khách hàng");
            System.out.println("4. Danh sách khách hàng");
            System.out.println("5. Tìm theo mã/tên");
            System.out.println("0. Quay lại");
            System.out.print("Chọn: ");
            String c = sc.nextLine().trim();
            if (c.equals("0")) break;
            switch (c) {
                case "1": themKH(); break;
                case "2": suaKH(); break;
                case "3": xoaKH(); break;
                case "4": dsKH(); break;
                case "5": timKH(); break;
                default: System.out.println("Không hợp lệ.");
            }
        }
    }

    private static void themKH() {
        System.out.print("Mã KH: "); String ma = sc.nextLine().trim();
        System.out.print("Họ tên: "); String ten = sc.nextLine().trim();
        System.out.print("Điện thoại: "); String dt = sc.nextLine().trim();
        System.out.print("Email: "); String email = sc.nextLine().trim();
        System.out.print("Hạng (Silver/Gold/Platinum): "); String hang = sc.nextLine().trim();
        KhachHang kh = new KhachHang(ma, ten, dt, email, hang);
        if (qlKH.themKhachHang(kh)) System.out.println("Thêm thành công.");
        else System.out.println("Mã đã tồn tại.");
    }

    private static void suaKH() {
        System.out.print("Mã KH cần sửa: "); String ma = sc.nextLine().trim();
        if (!qlKH.timTheoMa(ma).isPresent()) { System.out.println("Không tìm thấy."); return; }
        System.out.print("Họ tên mới: "); String ten = sc.nextLine().trim();
        System.out.print("Điện thoại mới: "); String dt = sc.nextLine().trim();
        System.out.print("Email mới: "); String email = sc.nextLine().trim();
        System.out.print("Hạng mới: "); String hang = sc.nextLine().trim();
        KhachHang kh = new KhachHang(ma, ten, dt, email, hang);
        if (qlKH.suaKhachHang(ma, kh)) System.out.println("Sửa thành công."); else System.out.println("Sửa thất bại.");
    }

    private static void xoaKH() {
        System.out.print("Mã KH cần xóa: "); String ma = sc.nextLine().trim();
        if (qlKH.xoaKhachHang(ma)) System.out.println("Xóa thành công.");
        else System.out.println("Xóa thất bại hoặc không tìm thấy.");
    }

    private static void dsKH() {
        System.out.println("\n--- DANH SÁCH KHÁCH HÀNG ---");
        for (KhachHang kh : qlKH.getDanhSach()) System.out.println(kh);
    }

    private static void timKH() {
        System.out.print("Tìm theo (1) mã (2) tên: ");
        String c = sc.nextLine().trim();
        if (c.equals("1")) {
            System.out.print("Nhập mã: ");
            qlKH.timTheoMa(sc.nextLine().trim()).ifPresentOrElse(
                    k -> System.out.println(k),
                    () -> System.out.println("Không tìm thấy")
            );
        } else {
            System.out.print("Nhập tên (phần): ");
            qlKH.timTheoTen(sc.nextLine().trim()).forEach(System.out::println);
        }
    }

    // ========== HÓA ĐƠN ==========
    private static void menuHoaDon() {
        while (true) {
            System.out.println("\n--- HÓA ĐƠN ---");
            System.out.println("1. Tạo hóa đơn mới");
            System.out.println("2. Xem danh sách hóa đơn");
            System.out.println("3. Tìm hóa đơn theo mã");
            System.out.println("0. Quay lại");
            System.out.print("Chọn: ");
            String c = sc.nextLine().trim();
            if (c.equals("0")) break;
            switch (c) {
                case "1": taoHoaDon(); break;
                case "2": dsHD(); break;
                case "3": timHD(); break;
                default: System.out.println("Không hợp lệ.");
            }
        }
    }

    private static void taoHoaDon() {
        System.out.print("Mã HĐ: "); String maHD = sc.nextLine().trim();
        System.out.print("Mã KH (để trống nếu vãng lai): "); String maKH = sc.nextLine().trim();
        HoaDon hd = new HoaDon(maHD, LocalDate.now(), maKH.isEmpty() ? null : maKH);
        while (true) {
            System.out.print("Nhập mã SP (0 để kết thúc): ");
            String maSP = sc.nextLine().trim();
            if (maSP.equals("0")) break;
            var spOpt = qlSP.timTheoMa(maSP);
            if (!spOpt.isPresent()) { System.out.println("Không tìm thấy SP."); continue; }
            SanPham sp = spOpt.get();
            System.out.print("Số lượng: "); int sl = Integer.parseInt(sc.nextLine());
            if (sp.getSoLuongTon() < sl) { System.out.println("Không đủ tồn."); continue; }
            ChiTietHoaDon ct = new ChiTietHoaDon(sp.getMaSP(), sp.getTenSP(), sl, sp.getGiaBan());
            hd.themChiTiet(ct);
            System.out.println("Thêm vào HĐ: " + ct);
        }
        if (hd.getDanhSach().isEmpty()) { System.out.println("Hóa đơn rỗng, hủy."); return; }
        if (qlHD.taoHoaDon(hd)) System.out.println("Tạo hóa đơn thành công."); else System.out.println("Tạo hóa đơn thất bại.");
    }

    private static void dsHD() {
        System.out.println("\n--- DANH SÁCH HÓA ĐƠN ---");
        for (HoaDon hd : qlHD.getDanhSach()) System.out.println(hd + "\n");
    }

    private static void timHD() {
        System.out.print("Nhập mã HĐ: ");
        qlHD.timTheoMa(sc.nextLine().trim()).ifPresentOrElse(
                System.out::println,
                () -> System.out.println("Không tìm thấy.")
        );
    }

    // ========== THỐNG KÊ ==========
    private static void menuThongKe() {
        while (true) {
            System.out.println("\n--- THỐNG KÊ ---");
            System.out.println("1. Doanh thu theo khoảng thời gian");
            System.out.println("2. Top sản phẩm bán chạy");
            System.out.println("0. Quay lại");
            System.out.print("Chọn: ");
            String c = sc.nextLine().trim();
            if (c.equals("0")) break;
            switch (c) {
                case "1": thongKeDoanhThu(); break;
                case "2": thongKeTopSP(); break;
                default: System.out.println("Không hợp lệ.");
            }
        }
    }

    private static void thongKeDoanhThu() {
        try {
            System.out.print("Từ ngày (YYYY-MM-DD): "); LocalDate from = LocalDate.parse(sc.nextLine().trim());
            System.out.print("Đến ngày (YYYY-MM-DD): "); LocalDate to = LocalDate.parse(sc.nextLine().trim());
            double dt = qlHD.doanhThuTrongKhoang(from, to);
            System.out.printf("Doanh thu từ %s đến %s = %.2f\n", from, to, dt);
        } catch (Exception e) {
            System.out.println("Định dạng ngày không hợp lệ.");
        }
    }

    private static void thongKeTopSP() {
        System.out.print("Top N: ");
        int n = Integer.parseInt(sc.nextLine());
        List<SanPham> top = qlSP.topBanChay(n, qlHD.getDanhSach());
        if (top.isEmpty()) System.out.println("Chưa có dữ liệu bán hàng.");
        else {
            System.out.println("Top sản phẩm bán chạy:");
            int i = 1;
            for (SanPham sp : top) {
                System.out.println(i++ + ". " + sp);
            }
        }
    }
}
