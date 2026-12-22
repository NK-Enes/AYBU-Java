package Mini;

/*
Askeri Saat / Süre Toplama (HH:MM + dk)
Bir başlangıç saati ("23:45" gibi 24 saatlik format) ve eklenecek dakika (int addMinutes = 90, negatif olmasın veya ekstra bonus olarak çok büyük bir sayı
verilsin, örn. 1500 dk) al.

Yeni saati yine "HH:MM" formatında döndür ("23:45" + 90 -> "01:15").

Kural: LocalTime gibi hazır tarih/saat kütüphanesi yasak. split/substring, % (mod), / ve tek haneli çıktıda başına 0 ekleme (String.format("%02d:%02d", ...)
veya manuel) kullan.
 */

import java.util.Scanner;

public class _22_12_HW_1 {
    static void clock_flipper(int hour, int min){
        if (hour >= 24){
            hour -= 24;
        }
        System.out.printf("%d:%d",hour,min);
    }

    static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String user_input = input.nextLine();
        int hour,min;
        String[] user_input_parse = user_input.split(":");
        hour = Integer.parseInt(user_input_parse[0]);
        min = Integer.parseInt(user_input_parse[1]);
        int add_min = input.nextInt() + min;

        int add_hour = add_min/60;
        add_min -= add_hour * 60;
        clock_flipper(hour+add_hour,add_min);
    }
}
