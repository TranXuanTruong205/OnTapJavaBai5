import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DateTimeFormatter df = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        // ===== Tao du lieu mau =====
        ArrayList<Nguoi> tv1 = new ArrayList<>();
        tv1.add(new Nguoi("Nguyen Van A", LocalDate.parse("15/09/1945", df), "Nghi huu"));
        tv1.add(new Nguoi("Tran Thi B", LocalDate.parse("20/05/1950", df), "Noi tro"));
        HoDan ho1 = new HoDan("101", tv1);

        ArrayList<Nguoi> tv2 = new ArrayList<>();
        tv2.add(new Nguoi("Le Van C", LocalDate.parse("12/01/1970", df), "Cong nhan"));
        tv2.add(new Nguoi("Pham Thi D", LocalDate.parse("02/03/1975", df), "Giao vien"));
        HoDan ho2 = new HoDan("102", tv2);

        ArrayList<Nguoi> tv3 = new ArrayList<>();
        tv3.add(new Nguoi("Do Van E", LocalDate.parse("01/01/1944", df), "Nghi huu"));
        HoDan ho3 = new HoDan("103", tv3);

        KhuPho kp = new KhuPho();
        kp.themHo(ho1);
        kp.themHo(ho2);
        kp.themHo(ho3);

        // ===== Nhap bo sung =====
        System.out.print("Nhap so ho dan muon bo sung: ");
        int soHoThem = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < soHoThem; i++) {
            System.out.println("--- Nhap thong tin ho dan thu " + (i + 1) + " ---");
            System.out.print("Nhap so nha: ");
            String soNha = sc.nextLine();
            System.out.print("Nhap so thanh vien: ");
            int soTV = Integer.parseInt(sc.nextLine());

            ArrayList<Nguoi> dsNguoi = new ArrayList<>();
            for (int j = 0; j < soTV; j++) {
                System.out.println("  Thanh vien " + (j + 1) + ":");
                System.out.print("    Ho ten: ");
                String ten = sc.nextLine();
                System.out.print("    Ngay sinh (dd/MM/yyyy): ");
                LocalDate ns = LocalDate.parse(sc.nextLine(), df);
                System.out.print("    Nghe nghiep: ");
                String nghe = sc.nextLine();
                dsNguoi.add(new Nguoi(ten, ns, nghe));
            }
            kp.themHo(new HoDan(soNha, dsNguoi));
        }

        // ===== Hien thi ho co nguoi 80 tuoi =====
        kp.hienThiNguoi80Tuoi();
        sc.close();
    }
}
