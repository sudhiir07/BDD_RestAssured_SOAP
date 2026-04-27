Feature: Temperature Conversion

  Scenario Outline: Convert Celsius to Fahrenheit
    Given I prepare SOAP request with temperature <celsius> and xmlFileName "celsiusToFahrenheit"
    When I send request to CelsiusToFahrenheit API
    Then I should get Fahrenheit value as <fahrenheit>

    Examples:
      | celsius | fahrenheit |
      | 30      | 86         |
      | 0       | 32         |
      | 100     | 212        |
      | -10     | 14         |
      
      
      
      
Scenario Outline: Convert Fahrenheit to Celsius     
Given I prepare SOAP request with temperature <fahrenheit> and xmlFileName "fahrenheitToCelsius"
    When I send request to FahrenheitToCelsius API
    Then I should get Celsius value as <celsius>

    Examples:
      | celsius | fahrenheit |
      | 30      | 86         |
      | 0       | 32         |
      | 100     | 212        |
      | -10     | 14         |