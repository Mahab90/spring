import java.util.HashMap;
import java.util.Map;

public class main {
    public static void main(String[] args) {
        String texte = "a b a c b a c c a c a b c a c b a a a b b b b c c c ";
        
        // 1. Découper le texte en un tableau de mots à chaque espace
        String[] mots = texte.split(" ");
        
        // 2. Créer la Map pour stocker le mot (clé) et son compteur (valeur)
        Map<String, Integer> occurrences = new HashMap<>();
         // 3. Parcourir chaque mot et mettre à jour son compteur
        for (String mot : mots) {
            int compteurActuel = occurrences.getOrDefault(mot, 0);
            occurrences.put(mot, compteurActuel + 1);
        }
        
        // 4. Afficher le résultat final
        System.out.println(occurrences); // Affiche : {a=3, b=2, c=1}
    }
}
