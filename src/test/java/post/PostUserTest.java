package post;

import base.BaseTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import java.util.Map;

public class PostUserTest extends BaseTest {

    @Test
    void crearUsuario201() {
    System.out.println("[INICIO] Test: crearUsuario201");
    given()
            .header("x-api-key", "reqres-free-v1")
            .header("Content-Type", "application/json")
            .body(Map.of("name", "Antonieta", "job", "QA"))
        .when()
            .post("/api/users")
        .then()
            .statusCode(201)
            .time(lessThan(SLA_MS))
            .header("Content-Type", startsWith("application/json"))
            .body("name", equalTo("Antonieta"))
            .body("job", equalTo("QA"))
            .body("id", not(emptyOrNullString()))
            .body("createdAt", not(emptyOrNullString()));
        System.out.println("[EXITO] Test: crearUsuario201");
    }

    @Test
    void registrarSinPassword400() {
    System.out.println("[INICIO] Test: registrarSinPassword400");
    given()
            .header("x-api-key", "reqres-free-v1")
            .header("Content-Type", "application/json")
            .body(Map.of("email", "eve.holt@reqres.in")) // sin password
        .when()
            .post("/api/register")
        .then()
            .statusCode(400)
            .body("error", equalTo("Missing password"));
        System.out.println("[EXITO] Test: registrarSinPassword400");
    }
}