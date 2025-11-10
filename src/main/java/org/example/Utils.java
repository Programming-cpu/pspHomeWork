package org.example;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;

public class Utils {

    public static List<String> readArena(String fileName) throws IOException {
        try (InputStream in = Utils.class.getResourceAsStream("/arena1.txt")) {
            if (in == null) throw new FileNotFoundException("arena1.txt not found in resources");
            return new BufferedReader(new InputStreamReader(in)).lines().collect(Collectors.toList());
        }
    }
}
