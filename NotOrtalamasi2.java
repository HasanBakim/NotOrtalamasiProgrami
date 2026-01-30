import java.util.Scanner;


public class NotOrtalamasi2 {
    public static void main(String[] args) {

        int turkce, matematik, fizik, ingilizce;

        Scanner input = new Scanner(System.in);

        System.out.println("Lütfen istenilen bilgileri giriniz.");

        System.out.print("Türkçe Notunuz:");
        turkce = input.nextInt();

        System.out.print("Matematik Notunuz:");
        matematik = input.nextInt();

        System.out.print("Fizik Notunuz:");
        fizik = input.nextInt();

        System.out.print("İngilizce Notunuz:");
        ingilizce = input.nextInt();

        int ortalama = (turkce + matematik + fizik + ingilizce) / 4;

        boolean kosul1 = ortalama >= 60;
        boolean kosul2 = ortalama < 60;
        boolean sonuc = !kosul2;
        String str = sonuc ? "Sınıfı Geçtiniz": "Sınıfta Kaldınız";

            System.out.println("Not Ortalamanız " + ortalama + " " + str);
        
    }
    
}
