package utils;

public class XmlModifier {
    public static String update(String xml, String key, String value) {
        return xml.replace(key, value);
    }
}