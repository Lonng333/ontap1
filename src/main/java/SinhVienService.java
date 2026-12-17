import java.util.*;
public class SinhVienService {
   private final List<SinhVien> sv = new ArrayList<>();

    public List<SinhVien> getSv() {
        return sv;
    }

    public SinhVien timtheoma(String maSV){
        for (SinhVien s:sv         ) {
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

    public boolean sua(SinhVien s){
        validate(s);
        SinhVien svcu = timtheoma(s.getMaSV());
        if (svcu == null )
            throw new IllegalArgumentException("Sv cu 0 hop le");
        svcu.setMaSV(s.getMaSV());
        svcu.setTen(s.getTen());
        svcu.setTuoi(s.getTuoi());
        svcu.setDiemTrungBinh(s.getDiemTrungBinh());
        svcu.setChuyenNganh(s.getChuyenNganh());
        return  true;
    }

    public void validate(SinhVien sv){
        if (sv == null)
            throw new IllegalArgumentException(" sv 0 hop le");
        if (sv.getMaSV() == null || sv.getMaSV().trim().isEmpty())
            throw new IllegalArgumentException("ma sv 0 hop le");
        if (sv.getTen() == null || sv.getTen().trim().isEmpty())
            throw new IllegalArgumentException("ten sv 0 hop le");
        if (sv.getChuyenNganh() == null || sv.getChuyenNganh().trim().isEmpty())
            throw new IllegalArgumentException("chuyen nganh sv 0 hop le");
        if (sv.getTuoi() < 0)
            throw new IllegalArgumentException("tuoi sv 0 hop le");
        if (sv.getDiemTrungBinh() < 0 || sv.getDiemTrungBinh() > 10)
            throw new IllegalArgumentException("dtb sv 0 hop le");
    }
}
