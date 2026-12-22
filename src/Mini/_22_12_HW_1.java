package Mini;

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
