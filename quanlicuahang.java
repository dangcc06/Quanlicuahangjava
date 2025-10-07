class SanPham {
    private String tenSanPham;
    private double gia;
    private int soLuong;
    private String loaiSanPham;
    private String chiTiet;

    public SanPham(String tenSanPham, double gia, int soLuong, String loaiSanPham, String chiTiet) {
        this.tenSanPham = tenSanPham;
        this.gia = gia;
        this.soLuong = soLuong;
        this.loaiSanPham = loaiSanPham;
        this.chiTiet = chiTiet;
    }

    public double getGia() {
        return gia;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public String getTenSanPham() {
        return tenSanPham;
    }

    public String getLoaiSanPham() {
        return loaiSanPham;
    }

    @Override
    public String toString() {
        return tenSanPham + " (" + loaiSanPham + ") - " + gia + " VND x" + soLuong + "\n   → Chi tiết: " + chiTiet;
    }
}
class PhuongThucThanhToan {
    protected String tenPhuongThuc;
    protected String chiTiet;

    public PhuongThucThanhToan(String tenPhuongThuc, String chiTiet) {
        this.tenPhuongThuc = tenPhuongThuc;
        this.chiTiet = chiTiet;
    }

    public void thanhToan(double tongTien, String tenKhachHang) {
        System.out.println("Khách hàng " + tenKhachHang + " thanh toán " + tongTien + " VND qua " + tenPhuongThuc + ".");
        System.out.println("Chi tiết: " + chiTiet);
    }
}
class Donhang {
    private String tenKhachHang;
    private SanPham[] sanPhams;
    private double tongTien;
    private String trangThai;
    private PhuongThucThanhToan phuongThucThanhToan;

    public Donhang(String tenKhachHang, SanPham[] sanPhams, PhuongThucThanhToan phuongThucThanhToan) {
        this.tenKhachHang = tenKhachHang;
        this.sanPhams = sanPhams;
        this.phuongThucThanhToan = phuongThucThanhToan;
        this.trangThai = "Chưa thanh toán";
    }

    public double tinhTongTien() {
        tongTien = 0;
        for (SanPham sp : sanPhams) {
            tongTien += sp.getGia() * sp.getSoLuong();
        }
        return tongTien;
    }

    public void hienThiDonHang() {
        System.out.println("=== ĐƠN HÀNG CỦA KHÁCH: " + tenKhachHang + " ===");
        for (SanPham sp : sanPhams) {
            System.out.println(sp);
        }
        System.out.println("Tổng tiền: " + tinhTongTien() + " VND");
        System.out.println("Trạng thái: " + trangThai);
    }

    public void thanhToan() {
        tongTien = tinhTongTien();
        phuongThucThanhToan.thanhToan(tongTien, tenKhachHang);
        trangThai = "Đã thanh toán";
        System.out.println("=> Trạng thái đơn hàng: " + trangThai);
    }
}

public class quanlicuahang {
    public static void main(String[] args) {
        
        SanPham sp1 = new SanPham("Điện thoại Samsung", 12000000, 1, "Điện tử", "Bảo hành 12 tháng");
        SanPham sp2 = new SanPham("Bánh ngọt", 45000, 2, "Thực phẩm", "HSD: 10/2025");

        SanPham[] gioHang = { sp1, sp2 };

        
        PhuongThucThanhToan pt1 = new PhuongThucThanhToan("Tiền mặt", "Thanh toán trực tiếp tại quầy");

       
        Donhang donHang = new Donhang("Nguyễn Văn A", gioHang, pt1);

        
        donHang.hienThiDonHang();
        donHang.thanhToan();
    }
}
