package hust.soict.computerscience.garbage;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class NoGarbage {
    public static void main(String[] args) throws IOException {
        Path path = (args.length > 0) ? Paths.get(args[0]) : createSampleFile();

        byte[] bytes = Files.readAllBytes(path);
        System.out.println("File size: " + bytes.length + " bytes");

        long start = System.currentTimeMillis();
        StringBuffer sb = new StringBuffer();
        for (byte b : bytes) {
            sb.append((char) b);    // appends into one growing buffer, no new String each time
        }
        String s = sb.toString();
        System.out.println("Done in " + (System.currentTimeMillis() - start) + " ms, length " + s.length());
    }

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