import java.util.List;
import java.util.Optional;

public interface LivreRepository {

    List<Livre> findAll();

    Optional<Livre> findById(Long id);

    void save(Livre livre);
}