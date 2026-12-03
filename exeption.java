
public class exeption {
    public static void main(String[] args) {
        try {
            int n = Integer.parseInt("1");
            } catch (NumberFormatException e) {
            System.out.println("Pas un nombre : " + e.getMessage());
            } finally {
            System.out.println("Toujours exécuté");
            }
    }

    
}
