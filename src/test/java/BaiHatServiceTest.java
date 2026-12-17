import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BaiHatServiceTest {
    private BaiHatService service;
    @BeforeEach
    void setUp(){
        service = new BaiHatService();
    }

    @Test
    public void HL_Bien2_50(){
        BaiHat bh =new BaiHat("BH01","Hoa","TrangN1",2.50f,"pop");
        assertTrue(service.themBaiHat(bh));
    }
    @Test
    public void HL_Bien2_60(){
        BaiHat bh =new BaiHat("BH02","Hoa","TrangN1",2.60f,"pop");
        assertTrue(service.themBaiHat(bh));
    }
    @Test
    public void HL_Bien6_90(){
        BaiHat bh =new BaiHat("BH03","Hoa","TrangN1",6.90f,"pop");
        assertTrue(service.themBaiHat(bh));
    }
    @Test
    public void HL_Bien7_00(){
        BaiHat bh =new BaiHat("BH04","Hoa","TrangN1",7.00f,"pop");
        assertTrue(service.themBaiHat(bh));
    }
    @Test
    public void KHL_Bien2_40(){
        BaiHat bh =new BaiHat("BH01","Hoa","TrangN1",2.40f,"pop");
        assertThrows(IllegalArgumentException.class, ()->service.themBaiHat(bh));
    }
    @Test
    public void KHL_maTrong(){
        BaiHat bh =new BaiHat("","Hoa","TrangN1",2.50f,"pop");
        assertThrows(IllegalArgumentException.class, ()->service.themBaiHat(bh));
    }
    @Test
    public void KHL_tenTrong(){
        BaiHat bh =new BaiHat("BH01","","TrangN1",2.50f,"pop");
        assertThrows(IllegalArgumentException.class, ()->service.themBaiHat(bh));
    }
    @Test
    public void KHL_tenCaSiTrong(){
        BaiHat bh =new BaiHat("BH01","Hoa","",2.50f,"pop");
        assertThrows(IllegalArgumentException.class, ()->service.themBaiHat(bh));
    }
    @Test
    public void KHL_theLoaiTrong(){
        BaiHat bh =new BaiHat("BH01","Hoa","TrangN1",2.50f,"");
        assertThrows(IllegalArgumentException.class, ()->service.themBaiHat(bh));
    }
}