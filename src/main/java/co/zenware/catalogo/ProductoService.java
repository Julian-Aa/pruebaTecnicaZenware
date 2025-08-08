
package co.zenware.catalogo;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@ApplicationScoped
public class ProductoService {

    private final Map<Long, Producto> store = new ConcurrentHashMap<>();
    private final AtomicLong seq = new AtomicLong(0);

    public List<Producto> list() {
        return new ArrayList<>(store.values());
    }

    public Optional<Producto> get(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    public Producto create(@Valid @NotNull Producto p) {
        long id = seq.incrementAndGet();
        p.setId(id);
        store.put(id, p);
        return p;
    }

    public boolean delete(Long id) {
        return store.remove(id) != null;
    }
}
