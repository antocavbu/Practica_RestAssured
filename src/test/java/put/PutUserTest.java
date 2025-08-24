package put;

import base.BaseTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import java.util.Map;

public class PutUserTest extends BaseTest {

    @Test
    void actualizarUsuario200() {
    System.out.println("[INICIO] Test: actualizarUsuario200");
    given()
            .header("x-api-key", "reqres-free-v1")
            .header("Content-Type", "application/json")
            .body(Map.of("name", "Antonieta", "job", "Senior QA"))
        .when()
            .put("/api/users/2")
        .then()
            .statusCode(200)
            .time(lessThan(SLA_MS))
            .header("Content-Type", startsWith("application/json"))
            .body("name", equalTo("Antonieta"))
            .body("job", equalTo("Senior QA"))
            .body("updatedAt", not(emptyOrNullString()));
        System.out.println("[EXITO] Test: actualizarUsuario200");
    }
}