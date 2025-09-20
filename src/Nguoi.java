import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.Period;

public class Nguoi {
    private String hoTen;
    private LocalDate ngaySinh;
    private String ngheNghiep;

    public Nguoi() {}
    public Nguoi(String hoTen, LocalDate ngaySinh, String ngheNghiep) {
    this.hoTen = hoTen;
    this.ngaySinh = ngaySinh;
    this.ngheNghiep = ngheNghiep;
}


    public void nhap(java.util.Scanner sc) {
        sc.nextLine(); // bo dong thua
        System.out.print("Nhap ho ten: ");
        hoTen = sc.nextLine();
        System.out.print("Nhap ngay sinh (dd/MM/yyyy): ");
        String ns = sc.nextLine();
        DateTimeFormatter df = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        ngaySinh = LocalDate.parse(ns, df);
        System.out.print("Nhap nghe nghiep: ");
        ngheNghiep = sc.nextLine();
    }

    public void hienThi() {
        DateTimeFormatter df = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        System.out.println("Ho ten: " + hoTen + 
                           ", Ngay sinh: " + ngaySinh.format(df) + 
                           ", Nghe nghiep: " + ngheNghiep);
    }

    public boolean is80TuoiHienNay() {
        int age = Period.between(ngaySinh, LocalDate.now()).getYears();
        return age == 80;
    }
}
