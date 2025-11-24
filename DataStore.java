import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class DataStore {
    private static final String FILE_SP = "products.ser";
    private static final String FILE_KH = "customers.ser";
    private static final String FILE_HD = "invoices.ser";

    @SuppressWarnings("unchecked")
    public static List<SanPham> loadSanPham() {
        return (List<SanPham>) loadObject(FILE_SP, new ArrayList<SanPham>());
    }

    @SuppressWarnings("unchecked")
    public static List<KhachHang> loadKhachHang() {
        return (List<KhachHang>) loadObject(FILE_KH, new ArrayList<KhachHang>());
    }

    @SuppressWarnings("unchecked")
    public static List<HoaDon> loadHoaDon() {
        return (List<HoaDon>) loadObject(FILE_HD, new ArrayList<HoaDon>());
    }

    public static void saveSanPham(List<SanPham> list) {
        saveObject(FILE_SP, list);
    }

    public static void saveKhachHang(List<KhachHang> list) {
        saveObject(FILE_KH, list);
    }

    public static void saveHoaDon(List<HoaDon> list) {
        saveObject(FILE_HD, list);
    }

    private static Object loadObject(String filename, Object defaultObj) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            return ois.readObject();
        } catch (Exception e) {
            // file không tồn tại hoặc lỗi -> trả về default
            return defaultObj;
        }
    }

    private static void saveObject(String filename, Object obj) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(obj);
            oos.flush();
        } catch (IOException e) {
            System.err.println("Lỗi lưu file " + filename + ": " + e.getMessage());
        }
    }
}
