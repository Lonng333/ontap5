public class SinhVien {
    private String maSV;
    private String ten;
    private String chuyenNganh;
    private int tuoi;
    private int kyHoc;
    private float dtb;

    public SinhVien(String maSV, String ten, String chuyenNganh, int tuoi, int kyHoc, float dtb) {
        this.maSV = maSV;
        this.ten = ten;
        this.chuyenNganh = chuyenNganh;
        this.tuoi = tuoi;
        this.kyHoc = kyHoc;
        this.dtb = dtb;
    }

    public String getMaSV() {
        return maSV;
    }

    public void setMaSV(String maSV) {
        this.maSV = maSV;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public String getChuyenNganh() {
        return chuyenNganh;
    }

    public void setChuyenNganh(String chuyenNganh) {
        this.chuyenNganh = chuyenNganh;
    }

    public int getTuoi() {
        return tuoi;
    }

    public void setTuoi(int tuoi) {
        this.tuoi = tuoi;
    }

    public int getKyHoc() {
        return kyHoc;
    }

    public void setKyHoc(int kyHoc) {
        this.kyHoc = kyHoc;
    }

    public float getDtb() {
        return dtb;
    }

    public void setDtb(float dtb) {
        this.dtb = dtb;
    }
}
