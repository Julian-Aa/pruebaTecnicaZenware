
package co.zenware.catalogo;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

@QuarkusTest
public class ProductoResourceTest {

    @Test
    void crearYObtener_ok() {
        Long id =
                given()
                        .contentType("application/json")
                        .body("{\"nombre\":\"Lapicero\",\"precio\":1000}")
                        .when()
                        .post("/productos")
                        .then()
                        .statusCode(201)
                        .body("id", notNullValue())
                        .body("nombre", equalTo("Lapicero"))
                        .extract().jsonPath().getLong("id");

        given()
                .when().get("/productos/" + id)
                .then()
                .statusCode(200)
                .body("id", equalTo(id.intValue()))
                .body("nombre", equalTo("Lapicero"));
    }

    @Test
    void obtener_noExiste_404() {
        given()
                .when().get("/productos/999999")
                .then()
                .statusCode(404)
                .body("code", equalTo(404))
                .body("message", equalTo("No encontrado"));
    }
}
