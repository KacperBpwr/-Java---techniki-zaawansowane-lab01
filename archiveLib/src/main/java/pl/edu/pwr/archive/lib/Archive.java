package pl.edu.pwr.archive.lib;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class Archive {

    public static void archive(Path path) throws IOException {

        if (path.toFile().isDirectory()){

        }


        Path normalized = path.toAbsolutePath().normalize();

        String fileName = normalized.getFileName().toString();
        Path zip = normalized.resolveSibling(fileName + ".zip");

        try (ZipOutputStream zos = new ZipOutputStream(Files.newOutputStream(zip))) {
            ZipEntry ze = new ZipEntry(fileName);
            zos.putNextEntry(ze);
            Files.copy(normalized, zos);
            zos.closeEntry();
        }
    }
}
