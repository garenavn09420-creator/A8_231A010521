package vn.edu.vhu.ltdd.a8fragment;

import java.util.LinkedHashSet;
import java.util.Set;

/**
 * Lớp logic thuần quản lý trạng thái bản tin đã đọc (hỗ trợ NC2 ViewModel và Unit Test).
 */
public class NewsStateLogic {

    private final Set<String> danhSachDaDoc = new LinkedHashSet<>();
    private String tinGanNhat = null;

    public void danhDauDaDoc(String tieuDe) {
        if (tieuDe == null || tieuDe.trim().isEmpty()) {
            return;
        }
        String clean = tieuDe.trim();
        danhSachDaDoc.add(clean);
        tinGanNhat = clean;
    }

    public String getTinGanNhat() {
        return tinGanNhat;
    }

    public int getSoTinDaDoc() {
        return danhSachDaDoc.size();
    }

    public boolean daDoc(String tieuDe) {
        return tieuDe != null && danhSachDaDoc.contains(tieuDe.trim());
    }
}
