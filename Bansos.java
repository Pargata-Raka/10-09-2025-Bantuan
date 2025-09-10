import java.util.Scanner;
public class Bansos {
    public static void main(String[] args) {
        Scanner hotdog = new Scanner(System.in);
        System.out.println("Input Gaji(Rp) : ");
        int Gaji = hotdog.nextInt();
        System.out.println("Input Jarak Rumah(Km) : ");
        int Jarak = hotdog.nextInt();

        System.out.println("Gaji = " + Gaji);
        System.out.println("Jarak Rumah (Km) : " + Jarak);

        if (Gaji < 2000000 && Jarak > 10) {
        System.out.println("Menerima Bantuan"); }
        else {
            System.out.println("Tidak Menerima Bantuan 😝");
        }

        hotdog.close();

    }
}
