package pl.edu.pwr.archive.lib;

import org.apache.commons.codec.digest.DigestUtils;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Hash {

    public static void hash(Path path) throws IOException {

        String hash;

        try (InputStream is = Files.newInputStream(path)) {
            hash = DigestUtils.sha256Hex(is);
        }

        Path directory = path.getParent();

        int count = 0;
        try (var stream = Files.list(directory)) {
            count = (int) stream
                    .filter(path1 -> {
                        String n = path1.getFileName().toString();
                        return n.startsWith(path.getFileName().toString()) && n.endsWith(".sha256");
                    })
                    .count();
        }

        if (count != 0) {
            String suffix = ".sha256x" + count;
            Path file = Paths.get(path + suffix);
            Files.writeString(file, hash);
        } else {
            Path file = Paths.get(path + ".sha256");
            Files.writeString(file, hash);
        }
    }

}
