
package co.zenware.catalogo;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class Producto {
    private Long id;

    @NotBlank(message = "nombre no puede estar vacío")
    private String nombre;

    @Min(value = 0, message = "precio debe ser >= 0")
    private double precio;

    public Producto() {}

    public Producto(Long id, String nombre, double precio) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public void aplicarImpuesto(double porcentaje) {
        if (porcentaje < 0 || porcentaje > 50) {
            throw new IllegalArgumentException("Porcentaje fuera de rango: " + porcentaje);
        }
        double factor = 1 + (porcentaje / 100.0);
        this.precio = Math.round(this.precio * factor * 100.0) / 100.0;
    }
}
