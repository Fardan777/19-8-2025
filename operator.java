import java.util.*;
 
public class operator {
    public static void main(String[]args) {
        Scanner input = new Scanner (System.in);
        System.out.println("masukkkan bilangan 1");
        int bil1 = input.nextInt();
        System.out.println("masukkan bilangan 2");
        int bil2 = input.nextInt();

        int jumlah = bil1+bil2;
        int kurang = bil1-bil2;
        int kali = bil1*bil2;
        int bagi = bil1/bil2;
        int sisa = bil1&bil2;

        System.out.println("bilanggan 1"+bil1);
        System.out.println("bilanggan 2"+bil2);
        System.out.println("hasil penjualan kedua bilangan"+jumlah);
        System.out.println("hasil perkalian kedua bilangan"+kali);
        System.out.println("hasil pembagian kedua bilangan"+bagi);
        System.out.println("hasil modulus kedua bilangan"+sisa);
    } }
