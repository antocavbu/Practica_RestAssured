
package base;

import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;

public class BaseTest {
    protected static final long SLA_MS = 1500L; // umbral simple de tiempo

    @BeforeAll
    static void setup() {
        RestAssured.baseURI = "https://reqres.in";
    }
}