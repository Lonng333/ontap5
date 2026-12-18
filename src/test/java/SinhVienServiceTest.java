import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SinhVienServiceTest {
    public SinhVienService service;
    @BeforeEach
    public void Setup(){
        service = new SinhVienService();
        service.them(new SinhVien("SV01","Long","SV",19,10,10f));
    }

    public  SinhVien dtb(float dtb){
        return new SinhVien("SV01","Long","SV",19,10,dtb);
    }

    @Test
    public void Test_01(){
        boolean thucte = service.sua(dtb(1f));
        assertTrue(thucte);
        assertEquals(1f,service.timtheoma("SV01").getDtb());
    }
    @Test
    public void Test_02(){
        boolean thucte = service.sua(dtb(1.1f));
        assertTrue(thucte);
        assertEquals(1.1f,service.timtheoma("SV01").getDtb());
    }
    @Test
    public void Test_05(){
        boolean thucte = service.sua(dtb(2f));
        assertTrue(thucte);
        assertEquals(2f,service.timtheoma("SV01").getDtb());
    }

    @Test
    public void Test_03(){
        boolean thucte = service.sua(dtb(9.1f));
        assertTrue(thucte);
        assertEquals(9.1f,service.timtheoma("SV01").getDtb());
    }

    @Test
    public void Test_04(){
        boolean thucte = service.sua(dtb(9f));
        assertTrue(thucte);
        assertEquals(9f,service.timtheoma("SV01").getDtb());
    }


    @Test
    public void Test_06(){
        assertThrows(IllegalArgumentException.class,()->service.sua(dtb(11f)));
    }

}