import java.util.Scanner;

public class NotOrtalamasi {
    public static void main(String[] args) {
        // Degiskenleri Olustur
    int mat, fizik, kimya, turkce, tarih, muzik;
    
        // Scanner Sınıfımızı Tanımladık
    Scanner inp = new Scanner(System.in);

        // Kullanıcıdan Degerleri Al
        System.out.print("Matematik Notunuz: ");
        mat = inp.nextInt();
        

        System.out.print("Fizik Notunuz: ");
        fizik = inp.nextInt();
        

        System.out.print("Kimya Notunuz: ");
        kimya = inp.nextInt();
        

        System.out.print("Türkçe Notunuz: ");
        turkce = inp.nextInt();
        

        System.out.print("Tarih Notunuz: ");
        tarih = inp.nextInt();
        

        System.out.print("Müzik Notunuz: ");
        muzik = inp.nextInt();
        // Sonucu Yazdırdık
    int toplam = (mat + fizik + kimya + turkce + tarih + muzik);
    double sonuc = (toplam / 6);
    
    System.out.println("Ortalamanız:" + sonuc );

        // 60 Puan Sınırına Göre Sınıfta Kalıp Kalmadığını Yazdırdık
        boolean kosul1 = sonuc >= 60;
        boolean kosul2 = sonuc < 60;
        boolean sonuc2 = !kosul2;
        String str = sonuc2 ? "Sınıfı Geçtiniz" : "Sınıfta Kaldınız";
        System.out.println(str);
        
        
    
    }
    
}
