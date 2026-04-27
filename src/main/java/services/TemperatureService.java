package services;

import constants.EndPoints;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class TemperatureService {

    private RequestSpecification request;

    public TemperatureService(RequestSpecification request) {
        this.request = request;
    }

    public Response convertCelsiusToFahrenheit(String xml) {

        return request.body(xml)
                .post(EndPoints.TEMP_SERVICE);
    }
}