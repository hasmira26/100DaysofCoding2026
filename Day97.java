public class Day97 {
    static void mira(int n){
        if (n > 5) {
            return ;
        }
        System.out.println(n);
        mira(n + 1);
    }
    public static void main(String[] args) {
        mira(1);
    }
}
