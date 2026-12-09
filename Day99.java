import java.util.Scanner;

public class Day99 {
    static boolean prima(int n){
        if (n < 2) {
            return  false;
        }
        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return  true;
    }
        static void tampilkan(int n) {
        if (n == 0) {
            return;
        }

        tampilkan(n - 1);

        if (prima(n)) {
            System.out.print(n + " ");
        }
    }
    public static void main(String[] args) {
        Scanner m = new Scanner(System.in);
        System.out.println("Masukkan N: ");
        int n = m.nextInt();
        tampilkan(n);
    }
}
