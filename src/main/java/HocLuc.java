public class HocLuc {
    public String xepLoai(double diem){
        if(diem<0.0||diem>10.0)
            throw new IllegalArgumentException("Diem ko nam trong khang 0.0-10.0");
        if (diem>=8){
            return "Xuất sắc";
        } else if(diem>=6){
            return "Giỏi";
        } else if(diem>=4){
            return "Trung bình";
        } else{
            return "Yếu";
        }
    }
}