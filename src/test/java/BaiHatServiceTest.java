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
        BaiHat bh= new BaiHat("BH01","Duc","MTP",2.50f,"pop");
        assertTrue(service.themBaiHat(bh));
    }
    @Test
    public void HL_Bien2_60(){
        BaiHat bh= new BaiHat("BH01","Duc","MTP",2.60f,"pop");
        assertTrue(service.themBaiHat(bh));
    }
    @Test
    public void HL_Bien6_90(){
        BaiHat bh= new BaiHat("BH01","Duc","MTP",6.90f,"pop");
        assertTrue(service.themBaiHat(bh));
    }
    @Test
    public void HL_Bien7_00(){
        BaiHat bh= new BaiHat("BH01","Duc","MTP",7.00f,"pop");
        assertTrue(service.themBaiHat(bh));
    }
    @Test
    public void KHL_Bien2_40(){
        BaiHat bh= new BaiHat("BH01","Duc","MTP",2.40f,"pop");
        assertThrows(IllegalArgumentException.class, ()->service.themBaiHat(bh));
    }
}