package utils;

import io.restassured.response.Response;

public class XPathUtil {
	public static String getValue(Response response, String path) {
	    return response.xmlPath().getString(path);
}
}