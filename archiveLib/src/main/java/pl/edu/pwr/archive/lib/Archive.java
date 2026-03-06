package pl.edu.pwr.archive.lib;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class Archive {

    public static void archive(Path path) throws IOException {

        Path normalized = path.toAbsolutePath().normalize();
        String fileName = normalized.getFileName().toString();
        Path zip = normalized.resolveSibling(fileName + ".zip");

        File file = path.toFile();

        try (ZipOutputStream zos = new ZipOutputStream(Files.newOutputStream(zip))) {

            if (path.toFile().isDirectory()) {
                archiveDir(file, fileName, zos);
            }else archiveFile(file, fileName, zos);
        }
    }

    private static void archiveDir(File file, String fileName, ZipOutputStream zos) throws IOException {
        if (file.isDirectory()){
            zos.putNextEntry(new ZipEntry(fileName + "\\"));
            zos.closeEntry();
            File[] children = file.listFiles();
            if (children == null) return;
            for (File child : children){
                archiveDir(child, fileName + "\\" + child.getName(), zos);
            }
            return;
        }
        archiveFile(file, fileName, zos);
    }

    private static void archiveFile(File file, String fileName, ZipOutputStream zos) throws IOException {
        ZipEntry ze = new ZipEntry(fileName);
        zos.putNextEntry(ze);
        Files.copy(file.toPath().toAbsolutePath().normalize(), zos);
        zos.closeEntry();
    }
}

