import java.lang.reflect.Member;
import java.util.Scanner;

public class Latihan {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        String nMember;
        double totalHarga, diskon, hargaBlender;
        

        System.out.println("Masukan harga blender = ");
        hargaBlender = input.nextDouble();
        
        System.out.println("Masukan total harga = ");
        totalHarga = input.nextDouble();

        System.out.println("Masukan Diskon = ");
        diskon = input.nextDouble();

        if ( nMember > 500.000) {
            System.out.println("DISKON 10%"); 
        } else {
            
        }
    }
    
}
