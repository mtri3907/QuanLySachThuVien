import java.time.LocalDate;

public class SachGiaoKhoa extends Sach {
    private String tinhTrang;

    public SachGiaoKhoa(String maSach, String tieuDe, String tacGia, int namXuatBan,
                        LocalDate ngayNhap, double donGia, int soLuong,
                        String nhaXuatBan, String tinhTrang) {
        super(maSach, tieuDe, tacGia, namXuatBan, ngayNhap, donGia, soLuong, nhaXuatBan);
        setTinhTrang(tinhTrang);
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) {
        if (tinhTrang == null
                || (!tinhTrang.equalsIgnoreCase("Mới") && !tinhTrang.equalsIgnoreCase("Moi")
                && !tinhTrang.equalsIgnoreCase("Cũ") && !tinhTrang.equalsIgnoreCase("Cu"))) {
            throw new IllegalArgumentException("Tình trạng sách giáo khoa chỉ nhận Mới/Moi hoặc Cũ/Cu.");
        }
        this.tinhTrang = (tinhTrang.equalsIgnoreCase("Mới") || tinhTrang.equalsIgnoreCase("Moi"))
                ? "Mới" : "Cũ";
    }

    @Override
    public double tinhThanhTien() {
        if (tinhTrang.equals("Mới")) {
            return getSoLuong() * getDonGia();
        }
        return getSoLuong() * getDonGia() * 0.5;
    }

    @Override
    public String getLoaiSach() {
        return "SGK";
    }

    @Override
    public String getThongTinBoSung() {
        return tinhTrang;
    }

    @Override
    public void hienThiThongTin() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return "===== SÁCH GIÁO KHOA =====\n" + super.toString()
                + "\nTình trạng: " + tinhTrang
                + "\nThành tiền: " + tinhThanhTien();
    }
}
