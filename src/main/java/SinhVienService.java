import java.util.ArrayList;
import java.util.List;

public class SinhVienService {
    private final List<SinhVien> sv = new ArrayList<>();

    public List<SinhVien> getSv() {
        return sv;
    }

    public SinhVien timtheoma(String maSV){
        for (SinhVien s :sv) {
            if(s.getMaSV().equals(maSV)){
                return s;
            }
        }
        return null;
    }

    public void them(SinhVien s){
        validate(s);
        sv.add(s);
    }

    public boolean sua(SinhVien svmoi){
        validate(svmoi);
        SinhVien svcu = timtheoma(svmoi.getMaSV());
        if (svmoi == null) throw new IllegalArgumentException("Sv 0 đc để trống");
        svcu.setMaSV(svmoi.getMaSV());
        svcu.setTen(svmoi.getTen());
        svcu.setTuoi(svmoi.getTuoi());
        svcu.setDtb(svmoi.getDtb());
        svcu.setChuyenNganh(svmoi.getChuyenNganh());
        svcu.setKyHoc(svmoi.getKyHoc());
        return true;
    }


    public void validate(SinhVien s){
        if (s == null) throw new IllegalArgumentException("Sinh viên 0 đc để trống");
        if (s.getMaSV() == null|| s.getMaSV().trim().isEmpty()) throw  new IllegalArgumentException("mã sv 0 hợp lệ");
        if (s.getTen() == null|| s.getTen().trim().isEmpty()) throw  new IllegalArgumentException("tên sv 0 hợp lệ");
        if (s.getChuyenNganh() == null|| s.getChuyenNganh().trim().isEmpty()) throw  new IllegalArgumentException("chuyên ngành sv 0 hợp lệ");
        if (s.getTuoi() < 0) throw  new IllegalArgumentException("tuoi sv 0 hợp lệ");
        if (s.getKyHoc() < 0) throw  new IllegalArgumentException("tuoi sv 0 hợp lệ");
        if (s.getDtb() < 0f || s.getDtb() > 10f) throw  new IllegalArgumentException("dtb sv 0 hợp lệ");
    }
}