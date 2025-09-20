import java.util.ArrayList;
import java.util.Scanner;

public class HoDan {
    private String soNha;
    private ArrayList<Nguoi> thanhVien = new ArrayList<>();
    public HoDan(String soNha, ArrayList<Nguoi> thanhVien) {
    this.soNha = soNha;
    this.thanhVien = thanhVien;
}
    public HoDan(){}
    public void nhap(Scanner sc) {
        sc.nextLine();
        System.out.print("Nhap so nha: ");
        soNha = sc.nextLine();
        System.out.print("Nhap so thanh vien: ");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.println("Nhap thong tin thanh vien thu " + (i + 1));
            Nguoi ng = new Nguoi();
            ng.nhap(sc);
            thanhVien.add(ng);
        }
    }

    public void hienThi() {
        System.out.println("So nha: " + soNha);
        for (Nguoi ng : thanhVien) {
            ng.hienThi();
        }
    }

    public boolean coNguoi80Tuoi() {
        for (Nguoi ng : thanhVien) {
            if (ng.is80TuoiHienNay()) return true;
        }
        return false;
    }
}
