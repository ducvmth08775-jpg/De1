import java.util.ArrayList;
import java.util.List;

public class BaiHatService {
    private List<BaiHat> dsBaiHat= new ArrayList<>();

    public boolean themBaiHat(BaiHat bh){
        if(bh == null){
            throw new IllegalArgumentException("Bai hat ko dc de trong");
        }
        if(bh.getMa()==null||bh.getMa().trim().isEmpty()||
        bh.getTen()==null||bh.getTen().trim().isEmpty()||
        bh.getTenCaSi()==null||bh.getTenCaSi().trim().isEmpty()||
        bh.getTheLoai()==null||bh.getTheLoai().trim().isEmpty()){
            throw new IllegalArgumentException("Cac truong ko dc de trong");
        }
        if(bh.getThoiLuong()<2.50f||bh.getThoiLuong()>7.00f){
            throw new IllegalArgumentException("Thoi luong bai hat ko nam trong khoang 2.50 - 7.00");
        }
        dsBaiHat.add(bh);
        return true;
    }
}
