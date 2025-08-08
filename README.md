# Prueba Técnica – Backend Developer (Java + Quarkus)

Implementación de micro-API de productos con Quarkus, persistencia en memoria y tests.

## Requisitos
- Java 17
- Maven 3.8+

## Ejecutar en modo dev
```bash
mvn quarkus:dev
```
La API quedará en `http://localhost:8080`.

## Endpoints
- `GET /productos` – lista todos
- `POST /productos` – crea un producto
- `GET /productos/{id}` – obtiene por ID (404 si no existe)
- `DELETE /productos/{id}` – elimina (204 o 404)

### Ejemplos `curl`
Crear:
```bash
# Producto 1
curl -i -X POST http://localhost:8080/productos \
  -H "Content-Type: application/json" \
  -d '{"nombre":"Cuaderno","precio":2500}'

# Producto 2
curl -i -X POST http://localhost:8080/productos \
  -H "Content-Type: application/json" \
  -d '{"nombre":"Lapicero","precio":1000}'

# Producto 3
curl -i -X POST http://localhost:8080/productos \
  -H "Content-Type: application/json" \
  -d '{"nombre":"Borrador","precio":500}'

# Producto 4
curl -i -X POST http://localhost:8080/productos \
  -H "Content-Type: application/json" \
  -d '{"nombre":"Regla 30cm","precio":1200}'

# Producto 5
curl -i -X POST http://localhost:8080/productos \
  -H "Content-Type: application/json" \
  -d '{"nombre":"Marcador Permanente","precio":3000}'
```

Listar:
```bash
curl -s http://localhost:8080/productos
```

Obtener por ID:
```bash
curl -s http://localhost:8080/productos/1
```

Eliminar:
```bash
curl -i -X DELETE http://localhost:8080/productos/1
```

### Validaciones
- `nombre` no vacío (`@NotBlank`)
- `precio` ≥ 0 (`@Min(0)`)
- Errores uniformes como `{"code":404,"message":"No encontrado"}`

## Tests
```bash
mvn -DskipITs test
```

## Respuestas conceptuales

### 5.3 Diagnóstico de logs

**Causa raíz:** Se intentó convertir la cadena `"abc"` a entero (`Integer.parseInt`) sin validación previa, provocando `NumberFormatException` y el fallo del job en **SimpleScheduler**.

**Prevención:**
- Validar que la cadena sea numérica antes de parsear (`matches("\\d+")` o Bean Validation).
- Manejar el error devolviendo valor por defecto, reintentando o descartando el job.

**Nivel de log recomendado:**
- **ERROR** si la excepción aborta el job.
- **WARN** si se detecta y maneja la entrada inválida sin interrumpir la ejecución.
### 5.4) AWS
- **EC2 vs Lambda:** **EC2** para cargas persistentes/long-running, control total del SO/red; **Lambda** para eventos intermitentes, autoescalado y picos.
- **Observabilidad:**
  - **CloudWatch:** métricas, logs y alarmas.
  - **X-Ray:** trazas distribuidas y análisis de latencia.
  - **CloudTrail:** auditoría de llamadas a la API de AWS y cambios.

### 5.5) SQL
- **Top 5 por precio > 100 000 (desc):**
```sql
SELECT id, nombre, precio
FROM productos
WHERE precio > 100000
ORDER BY precio DESC
LIMIT 5;
```
- **INDEX(nombre):** mejora la búsqueda cuando la consulta filtra o ordena por ese campo usando coincidencias desde el inicio del valor (ej. `WHERE nombre LIKE 'Ana%'`).
