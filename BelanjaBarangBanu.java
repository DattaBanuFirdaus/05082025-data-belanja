import java.util.Scanner;

public class BelanjaBarangBanu {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Masukkan Nama Barang 1: ");
        String barang1 = input.nextLine();
        System.out.println("Masukkan Harga 1: ");
        Double harga1 = input.nextDouble();
        
        input.nextLine();
        System.out.println("Masukkan Nama Barang 2: ");
        String barang2 = input.nextLine();
        System.out.println("Masukkan Harga 2: ");
        Double harga2 = input.nextDouble();


        System.out.println("=================");
        System.out.println("Barang yang dibeli : " + barang1 + " Dan " + barang2);
        System.out.println("Harga : " + harga1 + " Dan " + harga2);
    }
    
}
    

