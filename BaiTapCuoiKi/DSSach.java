import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public class DSSach {
    private ArrayList<Sach> danhSachSach = new ArrayList<>();

    public ArrayList<Sach> getDanhSachSach() {
        return danhSachSach;
    }

    // Nạp chồng 1: thêm một đối tượng Sach đã được tạo sẵn.
    public void themSach(Sach sach) throws DuLieuKhongHopLeException {
        if (sach == null) {
            throw new DuLieuKhongHopLeException("Thông tin sách không được rỗng.");
        }
        kiemTraMaSachChuaTonTai(sach.getMaSach());
        danhSachSach.add(sach);
    }

    // Nạp chồng 2: tạo và thêm sách giáo khoa từ thông tin nhập vào.
    public void themSach(String maSach, String tieuDe, String tacGia, int namXuatBan,
                         LocalDate ngayNhap, double donGia, int soLuong,
                         String nhaXuatBan, String tinhTrang) throws DuLieuKhongHopLeException {
        try {
            Sach sach = new SachGiaoKhoa(maSach, tieuDe, tacGia, namXuatBan,
                    ngayNhap, donGia, soLuong, nhaXuatBan, tinhTrang);
            themSach(sach);
        } catch (IllegalArgumentException e) {
            throw new DuLieuKhongHopLeException(e.getMessage());
        }
    }

    // Nạp chồng 3: tạo và thêm sách tham khảo từ thông tin nhập vào.
    public void themSach(String maSach, String tieuDe, String tacGia, int namXuatBan,
                         LocalDate ngayNhap, double donGia, int soLuong,
                         String nhaXuatBan, double thue) throws DuLieuKhongHopLeException {
        try {
            Sach sach = new SachThamKhao(maSach, tieuDe, tacGia, namXuatBan,
                    ngayNhap, donGia, soLuong, nhaXuatBan, thue);
            themSach(sach);
        } catch (IllegalArgumentException e) {
            throw new DuLieuKhongHopLeException(e.getMessage());
        }
    }

    private void kiemTraMaSachChuaTonTai(String maSach) throws DuLieuKhongHopLeException {
        for (Sach sach : danhSachSach) {
            if (sach.getMaSach().equalsIgnoreCase(maSach)) {
                throw new DuLieuKhongHopLeException("Mã sách đã tồn tại: " + maSach);
            }
        }
    }

    public void suaSach(String maSach, Sach sachMoi)
            throws KhongTimThaySachException, DuLieuKhongHopLeException {
        int viTri = timViTriTheoMa(maSach);
        if (viTri == -1) {
            throw new KhongTimThaySachException("Không tìm thấy sách có mã " + maSach);
        }
        if (sachMoi == null) {
            throw new DuLieuKhongHopLeException("Thông tin sách mới không hợp lệ.");
        }
        for (int i = 0; i < danhSachSach.size(); i++) {
            if (i != viTri && danhSachSach.get(i).getMaSach().equalsIgnoreCase(sachMoi.getMaSach())) {
                throw new DuLieuKhongHopLeException("Mã sách mới đã tồn tại.");
            }
        }
        danhSachSach.set(viTri, sachMoi);
    }

    public void xoaSach(String maSach) throws KhongTimThaySachException {
        int viTri = timViTriTheoMa(maSach);
        if (viTri == -1) {
            throw new KhongTimThaySachException("Không tìm thấy sách có mã " + maSach);
        }
        danhSachSach.remove(viTri);
    }

    public Sach timSach(String maSach) throws KhongTimThaySachException {
        int viTri = timViTriTheoMa(maSach);
        if (viTri == -1) {
            throw new KhongTimThaySachException("Không tìm thấy sách có mã " + maSach);
        }
        return danhSachSach.get(viTri);
    }

    private int timViTriTheoMa(String maSach) {
        for (int i = 0; i < danhSachSach.size(); i++) {
            if (danhSachSach.get(i).getMaSach().equalsIgnoreCase(maSach)) {
                return i;
            }
        }
        return -1;
    }

    public void hienThiDanhSach() {
        if (danhSachSach.isEmpty()) {
            System.out.println("Danh sách sách đang trống.");
            return;
        }
        for (Sach sach : danhSachSach) {
            sach.hienThiThongTin();
            System.out.println("------------------------------");
        }
    }

    public void thongKeTongTien() {
        double tongSachGiaoKhoa = 0;
        double tongSachThamKhao = 0;

        for (Sach sach : danhSachSach) {
            if (sach instanceof SachGiaoKhoa) {
                tongSachGiaoKhoa += sach.tinhThanhTien();
            } else if (sach instanceof SachThamKhao) {
                tongSachThamKhao += sach.tinhThanhTien();
            }
        }

        System.out.println("Tổng tiền sách giáo khoa: " + tongSachGiaoKhoa);
        System.out.println("Tổng tiền sách tham khảo: " + tongSachThamKhao);
        System.out.println("Tổng tiền tất cả sách: " + (tongSachGiaoKhoa + tongSachThamKhao));
    }

    public void tinhTrungBinhDonGiaSachThamKhao() {
        double tongDonGia = 0;
        int dem = 0;

        for (Sach sach : danhSachSach) {
            if (sach instanceof SachThamKhao) {
                tongDonGia += sach.getDonGia();
                dem++;
            }
        }

        if (dem == 0) {
            System.out.println("Chưa có sách tham khảo để tính trung bình.");
        } else {
            System.out.println("Trung bình đơn giá sách tham khảo: " + (tongDonGia / dem));
        }
    }

    public void xuatSachGiaoKhoaTheoNhaXuatBan(String nhaXuatBan) {
        boolean timThay = false;
        for (Sach sach : danhSachSach) {
            if (sach instanceof SachGiaoKhoa
                    && sach.getNhaXuatBan().equalsIgnoreCase(nhaXuatBan)) {
                sach.hienThiThongTin();
                System.out.println("------------------------------");
                timThay = true;
            }
        }
        if (!timThay) {
            System.out.println("Không tìm thấy sách giáo khoa của nhà xuất bản này.");
        }
    }

    // Ghi toàn bộ danh sách sách vào file SACH.TXT.
    public void ghiFile(String tenFile) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(tenFile))) {
            for (Sach sach : danhSachSach) {
                bw.write(sach.chuyenThanhDongFile());
                bw.newLine();
            }
        }
    }

    // Đọc file; dòng nào sai định dạng hoặc dữ liệu không hợp lệ sẽ được bỏ qua và báo lỗi.
    public void docFile(String tenFile) throws IOException {
        ArrayList<Sach> danhSachDocDuoc = new ArrayList<>();
        int soDongLoi = 0;
        int soDong = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(tenFile))) {
            String dong;
            while ((dong = br.readLine()) != null) {
                soDong++;
                try {
                    String[] p = dong.split("\\|", -1);
                    if (p.length != 10) {
                        throw new IllegalArgumentException("Sai số lượng trường dữ liệu.");
                    }

                    String loai = p[0];
                    String maSach = p[1];
                    String tieuDe = p[2];
                    String tacGia = p[3];
                    int namXuatBan = Integer.parseInt(p[4]);
                    LocalDate ngayNhap = LocalDate.parse(p[5]);
                    double donGia = Double.parseDouble(p[6]);
                    int soLuong = Integer.parseInt(p[7]);
                    String nhaXuatBan = p[8];

                    Sach sach;
                    if (loai.equals("SGK")) {
                        sach = new SachGiaoKhoa(maSach, tieuDe, tacGia, namXuatBan,
                                ngayNhap, donGia, soLuong, nhaXuatBan, p[9]);
                    } else if (loai.equals("STK")) {
                        double thue = Double.parseDouble(p[9]);
                        sach = new SachThamKhao(maSach, tieuDe, tacGia, namXuatBan,
                                ngayNhap, donGia, soLuong, nhaXuatBan, thue);
                    } else {
                        throw new IllegalArgumentException("Loại sách không hợp lệ.");
                    }

                    boolean trungMa = false;
                    for (Sach sachDaDoc : danhSachDocDuoc) {
                        if (sachDaDoc.getMaSach().equalsIgnoreCase(sach.getMaSach())) {
                            trungMa = true;
                            break;
                        }
                    }
                    if (trungMa) {
                        throw new IllegalArgumentException("Mã sách bị trùng.");
                    }
                    danhSachDocDuoc.add(sach);
                } catch (Exception e) {
                    soDongLoi++;
                    System.out.println("Bỏ qua dòng " + soDong + " vì dữ liệu không hợp lệ: " + e.getMessage());
                }
            }
        }

        danhSachSach = danhSachDocDuoc;
        System.out.println("Đã đọc " + danhSachSach.size() + " sách từ file.");
        if (soDongLoi > 0) {
            System.out.println("Có " + soDongLoi + " dòng dữ liệu không hợp lệ đã bị bỏ qua.");
        }
    }
}
