package get;

import base.BaseTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class GetUserTest extends BaseTest {

    @Test
    void debeObtenerUsuario200() {
    System.out.println("[INICIO] Test: debeObtenerUsuario200");
    given()
            .header("x-api-key", "reqres-free-v1")
        .when()
            .get("/api/users/2")
        .then()
            .statusCode(200)
            .time(lessThan(SLA_MS))
            .header("Content-Type", startsWith("application/json"))
            .body("data.id", equalTo(2))
            .body("data.email", endsWith("@reqres.in"))
            .body("data.avatar", not(emptyOrNullString()));
        System.out.println("[EXITO] Test: debeObtenerUsuario200");
    }

    @Test
    void usuarioInexistente404() {
    System.out.println("[INICIO] Test: usuarioInexistente404");
    given()
            .header("x-api-key", "reqres-free-v1")
        .when()
            .get("/api/users/23")
        .then()
            .statusCode(404)
            .body(equalTo("{}")); // reqres retorna {} en 404
        System.out.println("[EXITO] Test: usuarioInexistente404");
    }
}
