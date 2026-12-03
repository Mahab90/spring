import java.util.Scanner;

public class estPair {
    public static boolean estPair(int n) {
        return n % 2 == 0;
    }
    static Scanner clavier = new Scanner(System.in);
    public static void main(String[] args) {
       System.out.print("Entrez un nombre : "); 
        int n = clavier.nextInt();

        System.out.println(estPair(n)? n + " est pair" : n + " est impair"); // 4 est pair
    }
}
