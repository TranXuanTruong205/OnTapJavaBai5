import java.util.ArrayList;
import java.util.Scanner;

public class KhuPho {
    private ArrayList<HoDan> dsHo = new ArrayList<>();
    public void themHo(HoDan ho) {
    dsHo.add(ho);
}

    public void nhap(Scanner sc) {
        System.out.print("Nhap so ho dan: ");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.println("Nhap thong tin ho dan thu " + (i + 1));
            HoDan hd = new HoDan();
            hd.nhap(sc);
            dsHo.add(hd);
        }
    }

    public void hienThiNguoi80Tuoi() {
        System.out.println("Danh sach ho dan co nguoi 80 tuoi:");
        for (HoDan hd : dsHo) {
            if (hd.coNguoi80Tuoi()) {
                hd.hienThi();
                System.out.println("--------------------");
            }
        }
    }
}
