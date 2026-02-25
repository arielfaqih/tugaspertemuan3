//Buatlah algoritma dalam bahasa Java, yang menerima inputan tiga buah karakter,periksa apakah karakter memiliki urutan konsonan-vokal-konsonan (masukan adalah sebuah huruf dan merupakan huruf kecil)
import java.util.Scanner;
public class TUGAS2_NIMGANJIL_NO1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Masukkan tiga karakter: ");
        String input = scanner.nextLine();

        

        if (input.length() == 3) {
            char char1 = input.charAt(0);
            char char2 = input.charAt(1);
            char char3 = input.charAt(2);

            Boolean isVokal = "aeiou".indexOf(input.charAt(1)) != -1 || "AEIOU".indexOf(input.charAt(1)) != -1;
            Boolean isKonsonan = ("bcdfghjklmnpqrstvwxyz".indexOf(input.charAt(0)) != -1 || "BCDFGHJKLMNPQRSTVWXYZ".indexOf(input.charAt(0)) != -1) && ("bcdfghjklmnpqrstvwxyz".indexOf(input.charAt(2)) != -1 || "BCDFGHJKLMNPQRSTVWXYZ".indexOf(input.charAt(2)) != -1);


            if (isKonsonan && isVokal && isKonsonan) {
                System.out.println("Karakter memiliki urutan konsonan-vokal-konsonan.");
            } else {
                System.out.println("Karakter tidak memiliki urutan konsonan-vokal-konsonan.");
            }
        } else {
            System.out.println("Input harus terdiri dari tiga karakter.");
        }
    }

}