import java.util.Scanner;

public class kasir {
    public static void main(String[] args) {

        // Deklarasi variabel
        double hargaBlender, diskon = 0, totalBayar;
        String statusMember;

        Scanner input = new Scanner(System.in);

        // Input harga barang dan status
        System.out.print("Masukkan harga Blender: ");
        hargaBlender = input.nextDouble();
        input.nextLine(); // clear buffer

        System.out.print("Status Keanggotaan (member / nonMember): ");
        statusMember = input.nextLine();

        // Logika diskon hanya dengan operator perbandingan (tanpa equals)
        if (statusMember.compareTo("member") == 0 && hargaBlender > 500000) {
            diskon = hargaBlender * 0.10;  // diskon 10% untuk member
        } else if (statusMember.compareTo("nonMember") == 0 && hargaBlender > 1000000) {
            diskon = hargaBlender * 0.05;  // diskon 5% untuk non-member
        } else {
            diskon = 0; // tidak mendapat diskon
        }

        totalBayar = hargaBlender - diskon;

        // Output struk
        System.out.println("\n=== STRUK PEMBELIAN ===");
        System.out.println("Status Member  : " + statusMember);
        System.out.println("Harga Awal     : Rp " + hargaBlender);
        System.out.println("Diskon         : Rp " + diskon);
        System.out.println("Total Bayar    : Rp " + totalBayar);

        input.close();
    }
}
