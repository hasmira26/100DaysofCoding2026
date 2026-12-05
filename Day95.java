public class Day95 {
        static int penjumlahan(int a,int b) {
            return a + b;
        }
        static int pengurangan(int a, int b){
            return a-b;
        }
        static int pembagian(int a, int b){
            return a/b;
        }
        static int perkalian(int a, int b){
            return a*b;
        }
        
    public static void main(String[] args) {
       System.out.println("Penjumlahan: " + penjumlahan(10, 20));
       System.out.println("Pengurangan: " + pengurangan(140, 20));
       System.out.println("Pembagian: " + pembagian(25, 5));
       System.out.println("Perkalian: " + perkalian(5, 8));
    }
}
