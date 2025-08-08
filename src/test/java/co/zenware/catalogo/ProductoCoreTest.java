
package co.zenware.catalogo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProductoCoreTest {

    @Test
    void aplicarImpuesto_ok() {
        Producto p = new Producto(1L, "Test", 100.0);
        p.aplicarImpuesto(10.0);
        assertEquals(110.0, p.getPrecio());
    }

    @Test
    void aplicarImpuesto_fueraDeRango() {
        Producto p = new Producto(1L, "Test", 100.0);
        assertThrows(IllegalArgumentException.class, () -> p.aplicarImpuesto(60.0));
    }
}
