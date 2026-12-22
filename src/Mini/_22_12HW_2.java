package Mini;
/*
Jagged int[][] Transpozu ve Eksik Hücreler (Zorluk: 7/10)
int[][] matrix veriliyor. Satır uzunlukları eşit değil (örneğin {{1, 2, 3}, {4}, {5, 6}}), bazı satırlar null veya uzunluğu 0 olabilir.
Input format:
int (n) : toplam iç liste sayısı
int (mc) : her iç listede (m'lerde) max olacak değer)
int (m) : her liste içinde olacak int sayısı
int (x) : değerler

(üstteki liste için input)
INPUT : 3 3 3 1 2 3 1 4 2 5 6
FORMAT INPUT: {{1, 2, 3}, {4}, {5, 6}}
OUTPUT: {{1, 2, 3}, {4, 0, 0}, {5, 6, 0}}

İstenen: transpose(int[][] matrix) metodunu yaz. Eksik/null hücreler için 0 koy; giriş dizisini değiştirme.

Tuzak: maxCol hesabını null satırda patlatmadan yap.
 */

import java.util.Scanner;

public class _22_12HW_2 {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int m;
        int n = input.nextInt();
        int max_m = input.nextInt();
        int[][] values = new int[n][max_m];

        for (int i = 0; i < n;i++){
            m = input.nextInt();
            for (int j = 0; j < m; j++){
                values[i][j] = input.nextInt();
            }
            if (m == max_m) continue;
            for (int j = m;j < max_m;j++){
                values[i][j] = 0;
            }
        }

        // Writing part
        for(int i = 0;i < n;i++){
            for (int j = 0;j < max_m;j++){
                System.out.printf("%d ",values[i][j]);
            }
            System.out.println();
        }
    }
}
