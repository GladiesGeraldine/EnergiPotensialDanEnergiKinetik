import java.util.Scanner;
public class EnergiPotensialDanEnergiKinetik {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan nilai ketinggian : ");
        double ketinggian = input.nextInt();
        System.out.print("Masukkan nilai kecepatan : ");
        double kecepatan = input.nextInt();
        System.out.print("Masukkan nilai massa : ");
        double massa = input.nextInt();

        double EnergiPotensial = massa*10*ketinggian;
        double EnergiKinetik = massa*kecepatan*kecepatan/2;
        double EnergiMekanik = EnergiKinetik+EnergiPotensial;

        System.out.println("Energi potensial (gravitasi= 10m/s^2) = " +EnergiPotensial +" J");
        System.out.println("Energi kinetik = " +EnergiKinetik +" J");
        System.out.println("Energi Mekanik = " +EnergiMekanik +" J");
    input.close();}
}
