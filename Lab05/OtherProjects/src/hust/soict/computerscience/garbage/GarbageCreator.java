package hust.soict.computerscience.garbage;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class GarbageCreator {
    public static void main(String[] args) throws IOException {
        Path path = (args.length > 0) ? Paths.get(args[0]) : createSampleFile();

        byte[] bytes = Files.readAllBytes(path);
        System.out.println("File size: " + bytes.length + " bytes");

        long start = System.currentTimeMillis();
        String s = "";
        for (byte b : bytes) {
            s += (char) b;          // creates a brand-new String every iteration
        }
        System.out.println("Done in " + (System.currentTimeMillis() - start) + " ms, length " + s.length());
    }

    // Used when no file path is given: writes ~1 MB of text to a temp file
    private static Path createSampleFile() throws IOException {
        Path tmp = Files.createTempFile("garbage", ".txt");
        StringBuilder sb = new StringBuilder();
        while (sb.length() < 1_000_000) {
            sb.append("The quick brown fox jumps over the lazy dog.\n");
        }
        Files.writeString(tmp, sb.toString());
        return tmp;
    }
}