import java.util.Scanner;

public class ProgramGaji {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int pilih;

        do {
            System.out.println("\n=== MENU GAJI KARYAWAN ===");
            System.out.println("1. Hitung Gaji via Console");
            System.out.println("2. Buka GUI Swing");
            System.out.println("3. Keluar");
            System.out.print("Pilih: ");
            pilih = sc.nextInt();

            switch (pilih) {
                case 1:
                    System.out.print("Masukkan Golongan (A/B/C): ");
                    String gol = sc.next();
                    System.out.print("Masukkan Jam Lembur: ");
                    int jam = sc.nextInt();

                    Karyawan k = new Karyawan(gol, jam);

                    System.out.println("\n=== HASIL ===");
                    System.out.println("Gaji Pokok     : Rp " + k.getGajiPokok());
                    System.out.println("Persen Lembur  : " + k.getPersenLembur() + "%");
                    System.out.println("Gaji Lembur    : Rp " + k.hitungLembur());
                    System.out.println("Total Gaji     : Rp " + k.totalGaji());
                    break;

                case 2:
                    new FormGaji();
                    break;

                case 3:
                    System.out.println("Program selesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }

        } while (pilih != 3);
    }
}
