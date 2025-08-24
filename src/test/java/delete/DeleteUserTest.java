package delete;

import base.BaseTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class DeleteUserTest extends BaseTest {

    @Test
    void eliminarUsuario204() {
    System.out.println("[INICIO] Test: eliminarUsuario204");
    given()
            .header("x-api-key", "reqres-free-v1")
        .when()
            .delete("/api/users/2")
        .then()
            .statusCode(204)
            .body(emptyOrNullString()); // sin body
        System.out.println("[EXITO] Test: eliminarUsuario204");
    }
}
