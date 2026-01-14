//contoh aturcara mengira gaji bulanan pekerja
import java.util.Scanner;

public class latihanGlobal {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String namaPekerja;
        double kadarPembayaranGaji = 160;
        int bilhariBekerja;
		double gajiBulanan;
        

       
        System.out.println("Masukkan nama : ");
        namaPekerja = input.nextLine();

       
        System.out.println("\nMasukkan bilangan hari bekerja : ");
        bilhariBekerja = input.nextInt();

        
        while (bilhariBekerja > 31) {
            System.out.println("\nBilangan hari tidak boleh melebihi 31 hari ");
            System.out.println("\nMasukkan semula bilangan hari bekerja: ");
            bilhariBekerja = input.nextInt();
        }

   
        gajiBulanan = bilhariBekerja  * kadarPembayaranGaji;

        
       
        
        System.out.println("Rumusan gaji bulanan bagi " + namaPekerja);
        System.out.println("Jumlah  hari bekerja" + bilhariBekerja);
		System.out.println("GAJI SEBULAN ADALAH " + gajiBulanan);
       
     
    }
}
