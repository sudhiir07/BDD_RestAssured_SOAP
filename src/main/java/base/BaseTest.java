package base;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;

public class BaseTest {

	protected static RequestSpecification request;

    public static void setup() {  

        request = RestAssured.given()
                .relaxedHTTPSValidation()
                .baseUri("https://www.w3schools.com")
                .header("Content-Type", "text/xml");
    }
}