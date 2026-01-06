import java.util.Scanner;
public class burçprog {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int month, day;
        String horoscope = "";
        boolean isError = false;

        System.out.println("doğdunuz ayı giriniz:");
        month = input.nextInt();
        System.out.println("doğdunuz günü giriniz:");
        day = input.nextInt();

        if (month == 1) {
            if (day >= 1 && day <= 31) {
                if (day < 22) { horoscope = "Oğlak"; } else { horoscope = "Kova"; }
            } else { isError = true; }
        }
        else if (month == 2) {
            if (day >= 1 && day <= 29) { // Artık yıl kontrolü yoksa 29 idealdir
                if (day < 20) { horoscope = "Kova"; } else { horoscope = "Balık"; }
            } else { isError = true; }
        }
        else if (month == 3) {
            if (day >= 1 && day <= 31) {
                if (day < 21) {  horoscope = "Balık"; } else {  horoscope= "Koç"; }
            } else { isError = true; }
        }
        else if (month == 4) {
            if (day >= 1 && day <= 30) {
                if (day < 21) { horoscope = "Koç"; } else { horoscope = "Boğa"; }
            } else { isError = true; }
        }
        else if (month == 5) {
            if (day >= 1 && day <= 31) {
                if (day < 22) { horoscope = "Boğa"; } else { horoscope = "İkizler"; }
            } else { isError = true; }
        }
        else if (month == 6) {
            if (day >= 1 && day <= 30) {
                if (day < 23) { horoscope = "İkizler"; } else { horoscope  = "Yengeç"; }
            } else { isError = true; }
        }
        else if (month == 7) {
            if (day >= 1 && day <= 31) {
                if (day < 23) { horoscope = "Yengeç"; } else { horoscope = "Aslan"; }
            } else { isError = true; }
        }
        else if (month == 8) {
            if (day >= 1 && day <= 31) {
                if (day < 23) { horoscope = "Aslan"; } else { horoscope = "Başak"; }
            } else { isError = true; }
        }
        else if (month == 9) {
            if (day >= 1 && day <= 30) {
                if (day < 23) { horoscope = "Başak"; } else { horoscope = "Terazi"; }
            } else { isError = true; }
        }
        else if (month == 10) {
            if (day >= 1 && day <= 31) {
                if (day < 23) { horoscope = "Terazi"; } else {  horoscope = "Akrep"; }
            } else { isError = true; }
        }
        else if (month == 11) {
            if (day >= 1 && day <= 30) {
                if (day < 22) { horoscope = "Akrep"; } else { horoscope = "Yay"; }
            } else { isError = true; }
        }
        else if (month == 12) {
            if (day >= 1 && day <= 31) {
                if (day < 22) { horoscope = "Yay"; } else { horoscope = "Oğlak"; }
            } else { isError = true; }
        }
        else {
            // Ay 1-12 arasında değilse burası çalışır (Default durumu)
            isError = true;
        }

        if(isError){
            System.out.println("hatalı giriş yaptınız tekrar deneyiniz.");
        }else{
            System.out.println("merhaba , burcunuz : "+ horoscope);
        }
    }
}
