package utils;

public class XmlReader {
    public static String readXml(String path) throws Exception {
        return new String(java.nio.file.Files.readAllBytes(
                java.nio.file.Paths.get(path)));
    }
}
