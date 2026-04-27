package stepdefinations;

import base.BaseTest;
import io.cucumber.java.en.*;
import io.restassured.response.Response;
import services.TemperatureService;
import utils.XmlModifier;
import utils.XmlReader;

import static org.hamcrest.Matchers.*;

public class TemperatureStep extends BaseTest {

    String xml;
    Response response;
    TemperatureService service;

    @Given("I prepare SOAP request with temperature {int} and xmlFileName {string}")
    public void prepareRequest(int temp,String xmlFileName) throws Exception {

        service = new TemperatureService(request);

        xml = XmlReader.readXml("src/test/resources/xml/"+xmlFileName+".xml");
        xml = XmlModifier.update(xml, "${temp}", String.valueOf(temp));
    }

    @When("I send request to CelsiusToFahrenheit API")
    public void sendRequestCelsiusToFahrenheit() {

        response = service.convertCelsiusToFahrenheit(xml);
        response.prettyPrint();
    }
    
    
    @When("I send request to FahrenheitToCelsius API")
    public void sendRequestFahrenheitToCelsius() {

        response = service.convertCelsiusToFahrenheit(xml);
        response.prettyPrint();
    }

    @Then("I should get Fahrenheit value as {int}")
    public void validateResponseFahrenheit(int expected) {

        response.then()
                .statusCode(200)
                .body("**.find { it.name() == 'CelsiusToFahrenheitResult' }.text()",
                        equalTo(String.valueOf(expected)));
    }
    @Then("I should get Celsius value as {int}")
    public void validateResponseCelsius(int expected) {

        response.then()
                .statusCode(200)
                .body("**.find { it.name() == 'FahrenheitToCelsiusResult' }.text()",
                        equalTo(String.valueOf(expected)));
    }
}