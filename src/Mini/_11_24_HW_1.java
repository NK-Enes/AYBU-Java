package Mini;

/*
Kendisi hariç pozitif tam bölenlerinin toplamı kendisine eşit olan sayılara mükemmel sayı denir (örnek: 6 = 1 + 2 + 3, 28 = 1 + 2 + 4 + 7 + 14).

isPerfect(int number) adında, verilen sayının mükemmel sayı olup olmadığını kontrol eden bir boolean metodu yazınız (1 ve daha küçük sayılar için
false döndürmelidir). Ardından main metodu içinde 1 ile 10000 arasındaki (10000 hariç) tüm mükemmel sayıları ekrana yazdırınız.
 */

public class _11_24_HW_1 {
    public static boolean isPerfect (int number){
        if (number <= 1) return false;
        int total = 0;
        for (int current_number = number - 1 ; current_number != 0 ; current_number--){
            if (number % current_number == 0) total += current_number;
        }
        //System.out.println(total);
        return total == number;
    }
    public static void main (String[] args){
        boolean print;
        for (int i = 1; i < 10000; i++){
            print = isPerfect(i);
            if (print) System.out.println(i);
        }
    }
}
