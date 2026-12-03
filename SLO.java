import java.util.List;
import java.util.Optional;

public class SLO {

// STREAM : Séquence d'objets sur laquelle on peut appliquer des opérations de type fonctionnel (filter, map, reduce, ...)
//LAMBDA : Expression anonyme (fonction sans nom) qui peut être passée en paramètre d'une méthode
//OPTIONAL : Objet qui peut contenir une valeur ou être vide (null) pour éviter les NullPointerException
//SLO = Stream, Lambda, Optional
public static void main(String[] args) {
    
        List<String> prenoms = List.of("Moussa", "Amina", "Fatou", "Ali");

        // 1. On ouvre un STREAM sur la liste
        Optional<String> resultat = prenoms.stream()
            // 2. LAMBDA : on garde seulement ceux qui commencent par "A"
            .filter(p -> p.startsWith("A"))
            // 3. LAMBDA : on transforme le prénom en majuscules
            .map(p -> p.toUpperCase())
            // 4. On prend le premier trouvé (renvoie un OPTIONAL car il peut ne pas exister)
            .findFirst();

        // 5. Gestion sécurisée de l'OPTIONAL sans risque de crash
        String affiche = resultat.orElse("Aucun prénom trouvé");
        
        System.out.println(affiche); // Affiche : AMINA
    
}
   
}
