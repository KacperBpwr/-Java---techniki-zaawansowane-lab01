package pl.edu.pwr.archive.lib;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Verify {

    public static boolean verify(Path pathFirst, Path pathSecond) throws IOException {
        return Files.mismatch(pathFirst, pathSecond) == -1;
    }

}
