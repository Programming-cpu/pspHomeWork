package org.example;

import java.io.*;
import java.util.List;
import java.util.stream.Collectors;

public class Utils {
    private Utils() {
        /* This utility class should not be instantiated */
    }


    public static List<String> readArena(String fileName) throws IOException {
        try (InputStream in = Utils.class.getResourceAsStream(fileName)) {
            if (in == null) throw new FileNotFoundException(fileName + " not found in resources");
            return new BufferedReader(new InputStreamReader(in)).lines().collect(Collectors.toList());
        }
    }
}
