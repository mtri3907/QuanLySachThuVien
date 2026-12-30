import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    private static final String TEN_FILE = "SACH.TXT";
    private static final DateTimeFormatter DINH_DANG_NGAY = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DSSach dsSach = new DSSach();

        try {
            dsSach.docFile(TEN_FILE);
        } catch (FileNotFoundException e) {
            System.out.println("Chưa có file SACH.TXT. Chương trình sẽ bắt đầu với danh sách trống.");
        } catch (IOException e) {
            System.out.println("Không thể đọc file: " + e.getMessage());
        }

        int luaChon;
        do {
            hienThiMenu();
            luaChon = nhapSoNguyen(sc, "Nhập lựa chọn: ");

            try {
                switch (luaChon) {
                    case 1:
                        themSach(sc, dsSach);
                        break;
                    case 2:
                        suaSach(sc, dsSach);
                        break;
                    case 3:
                        System.out.print("Nhập mã sách cần xóa: ");
                        dsSach.xoaSach(sc.nextLine().trim());
                        System.out.println("Đã xóa sách.");
                        break;
                    case 4:
                        System.out.print("Nhập mã sách cần tìm: ");
                        Sach sach = dsSach.timSach(sc.nextLine().trim());
                        sach.hienThiThongTin();
                        break;
                    case 5:
                        dsSach.hienThiDanhSach();
                        break;
                    case 6:
                        dsSach.thongKeTongTien();
                        break;
                    case 7:
                        dsSach.tinhTrungBinhDonGiaSachThamKhao();
                        break;
                    case 8:
                        System.out.print("Nhập tên nhà xuất bản: ");
                        dsSach.xuatSachGiaoKhoaTheoNhaXuatBan(sc.nextLine().trim());
                        break;
                    case 9:
                        dsSach.ghiFile(TEN_FILE);
                        System.out.println("Đã lưu dữ liệu vào " + TEN_FILE);
                        break;
                    case 10:
                        dsSach.docFile(TEN_FILE);
                        break;
                    case 0:
                        dsSach.ghiFile(TEN_FILE);
                        System.out.println("Đã lưu dữ liệu. Kết thúc chương trình.");
                        break;
                    default:
                        System.out.println("Lựa chọn không hợp lệ.");
                }
            } catch (DuLieuKhongHopLeException | KhongTimThaySachException e) {
                System.out.println("Lỗi: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Dữ liệu không hợp lệ: " + e.getMessage());
            } catch (IOException e) {
                System.out.println("Lỗi đọc/ghi file: " + e.getMessage());
            }

        } while (luaChon != 0);

        sc.close();
    }

    private static void hienThiMenu() {
        System.out.println("\n========== QUẢN LÝ SÁCH THƯ VIỆN ==========");
        System.out.println("1. Thêm sách");
        System.out.println("2. Sửa thông tin sách");
        System.out.println("3. Xóa sách");
        System.out.println("4. Tìm kiếm sách theo mã");
        System.out.println("5. Hiển thị danh sách sách");
        System.out.println("6. Thống kê tổng tiền từng loại và tất cả sách");
        System.out.println("7. Tính trung bình đơn giá sách tham khảo");
        System.out.println("8. Xuất sách giáo khoa theo nhà xuất bản");
        System.out.println("9. Lưu dữ liệu vào file");
        System.out.println("10. Đọc dữ liệu từ file");
        System.out.println("0. Lưu và thoát");
        System.out.println("===========================================");
    }

    private static void themSach(Scanner sc, DSSach dsSach) throws DuLieuKhongHopLeException {
        System.out.println("Chọn loại sách: 1. Sách giáo khoa  2. Sách tham khảo");
        int loai = nhapSoNguyen(sc, "Lựa chọn: ");

        System.out.print("Mã sách: ");
        String maSach = sc.nextLine().trim();
        System.out.print("Tiêu đề: ");
        String tieuDe = sc.nextLine().trim();
        System.out.print("Tác giả: ");
        String tacGia = sc.nextLine().trim();
        int namXuatBan = nhapSoNguyen(sc, "Năm xuất bản: ");
        LocalDate ngayNhap = nhapNgay(sc);
        double donGia = nhapSoThuc(sc, "Đơn giá: ");
        int soLuong = nhapSoNguyen(sc, "Số lượng: ");
        System.out.print("Nhà xuất bản: ");
        String nhaXuatBan = sc.nextLine().trim();

        if (loai == 1) {
            System.out.print("Tình trạng (Mới/Cũ): ");
            String tinhTrang = sc.nextLine().trim();
            // Gọi phiên bản themSach dành cho sách giáo khoa.
            dsSach.themSach(maSach, tieuDe, tacGia, namXuatBan,
                    ngayNhap, donGia, soLuong, nhaXuatBan, tinhTrang);
        } else if (loai == 2) {
            double thue = nhapSoThuc(sc, "Thuế: ");
            // Gọi phiên bản themSach dành cho sách tham khảo.
            dsSach.themSach(maSach, tieuDe, tacGia, namXuatBan,
                    ngayNhap, donGia, soLuong, nhaXuatBan, thue);
        } else {
            throw new IllegalArgumentException("Loại sách phải là 1 hoặc 2.");
        }
        System.out.println("Đã thêm sách thành công.");
    }

    private static void suaSach(Scanner sc, DSSach dsSach)
            throws KhongTimThaySachException, DuLieuKhongHopLeException {
        System.out.print("Nhập mã sách cần sửa: ");
        String maSachCu = sc.nextLine().trim();
        dsSach.timSach(maSachCu);
        System.out.println("Nhập thông tin mới:");
        Sach sachMoi = nhapThongTinSach(sc);
        dsSach.suaSach(maSachCu, sachMoi);
        System.out.println("Đã cập nhật sách.");
    }

    private static Sach nhapThongTinSach(Scanner sc) {
        System.out.println("Chọn loại sách: 1. Sách giáo khoa  2. Sách tham khảo");
        int loai = nhapSoNguyen(sc, "Lựa chọn: ");

        System.out.print("Mã sách: ");
        String maSach = sc.nextLine().trim();
        System.out.print("Tiêu đề: ");
        String tieuDe = sc.nextLine().trim();
        System.out.print("Tác giả: ");
        String tacGia = sc.nextLine().trim();
        int namXuatBan = nhapSoNguyen(sc, "Năm xuất bản: ");
        LocalDate ngayNhap = nhapNgay(sc);
        double donGia = nhapSoThuc(sc, "Đơn giá: ");
        int soLuong = nhapSoNguyen(sc, "Số lượng: ");
        System.out.print("Nhà xuất bản: ");
        String nhaXuatBan = sc.nextLine().trim();

        if (loai == 1) {
            System.out.print("Tình trạng (Mới/Cũ): ");
            String tinhTrang = sc.nextLine().trim();
            return new SachGiaoKhoa(maSach, tieuDe, tacGia, namXuatBan,
                    ngayNhap, donGia, soLuong, nhaXuatBan, tinhTrang);
        } else if (loai == 2) {
            double thue = nhapSoThuc(sc, "Thuế: ");
            return new SachThamKhao(maSach, tieuDe, tacGia, namXuatBan,
                    ngayNhap, donGia, soLuong, nhaXuatBan, thue);
        }
        throw new IllegalArgumentException("Loại sách phải là 1 hoặc 2.");
    }

    private static int nhapSoNguyen(Scanner sc, String thongBao) {
        while (true) {
            try {
                System.out.print(thongBao);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập một số nguyên.");
            }
        }
    }

    private static double nhapSoThuc(Scanner sc, String thongBao) {
        while (true) {
            try {
                System.out.print(thongBao);
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập một số.");
            }
        }
    }

    private static LocalDate nhapNgay(Scanner sc) {
        while (true) {
            try {
                System.out.print("Ngày nhập (dd-MM-yyyy): ");
                return LocalDate.parse(sc.nextLine().trim(), DINH_DANG_NGAY);
            } catch (DateTimeParseException e) {
                System.out.println("Ngày không đúng định dạng. Ví dụ: 15-09-2026.");
            }
        }
    }
}
