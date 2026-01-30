import java.util.Scanner;

public class NotOrtalamasi3 {
    public static void main(String[] args) {
        int turkce, fizik, matematik, ingilizce;

        Scanner input = new Scanner(System.in);

        System.out.print("Lütfen Türkçe Notunuzu Giriniz:");
        turkce = input.nextInt();

        System.out.print("Lütfen Fizik Notunuzu Giriniz:");
        fizik = input.nextInt();

        System.out.print("Lütfen Matematik Notunuzu Giriniz:");
        matematik = input.nextInt();

        System.out.print("Lütfen İngilizce Notunuzu Giriniz:");
        ingilizce = input.nextInt();

    int ortalama = (turkce + fizik + matematik + ingilizce) / 4;
    boolean kosul1 = ortalama >= 60;
    boolean kosul2 = ortalama <60;
    boolean sonuc = !kosul2;

    String sonucstr = sonuc ? "Sınıfı Başarıyla Geçtiniz." : "Sınıfta kaldınız.";

    System.out.println("Not ortalamanız:" + ortalama + " " + sonucstr);

    }
    
}
