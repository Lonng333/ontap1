import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class SinhVienServiceTest {
    public SinhVienService sv;
    @BeforeEach
    public void setSv(){
        sv = new SinhVienService();
        sv.them(new SinhVien("SV01","Long",17,5f,"CNtt"));
    }

    public SinhVien diemtb(float diemTrungBinh){
        return new SinhVien("SV01","Long",17,diemTrungBinh,"CNtt");
    }

    @Test
    public void Test1_Hople(){
        boolean thucte = sv.sua(diemtb(1f));
        assertTrue(thucte);
        assertEquals(1f,sv.timtheoma("SV01").getDiemTrungBinh());
    }
    @Test
    public void Test2_Hople(){
        boolean thucte = sv.sua(diemtb(10f));
        assertTrue(thucte);
        assertEquals(10f,sv.timtheoma("SV01").getDiemTrungBinh());
    }
    @Test
    public void Test3_Hople(){
        boolean thucte = sv.sua(diemtb(9f));
        assertTrue(thucte);
        assertEquals(9f,sv.timtheoma("SV01").getDiemTrungBinh());
    }

    @Test
    public void Test4_0Hople(){
        SinhVien s = new SinhVien("SV01","Long",-1,5f,"CNtt");
        assertThrows(IllegalArgumentException.class,()->sv.them(s));
    }
    @Test
    public void Test5_0Hople(){
        SinhVien s = new SinhVien(null,"Long",-1,5f,"CNtt");
        assertThrows(IllegalArgumentException.class,()->sv.them(s));
    }
    @Test
    public void Test6_0Hople(){
        SinhVien s = new SinhVien("","Long",-1,5f,"CNtt");
        assertThrows(IllegalArgumentException.class,()->sv.them(s));
    }
}