import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class LivreRepositoryEnMemoire implements LivreRepository {

    // clé = id du livre, valeur = le livre (LinkedHashMap garde l'ordre d'ajout)
    private final Map<Long, Livre> livres = new LinkedHashMap<>();

    @Override
    public List<Livre> findAll() {
        return new ArrayList<>(livres.values());    // copie : l'appelant ne touche pas à la Map
    }

    @Override
    public Optional<Livre> findById(Long id) {
        return Optional.ofNullable(livres.get(id)); // vide si l'id n'existe pas
    }

    @Override
    public void save(Livre livre) {
        if (livre.getId() == null) {
            throw new IllegalArgumentException("Le livre doit avoir un id");
        }
        livres.put(livre.getId(), livre);           // ajoute, ou remplace si l'id existe déjà
    }
}