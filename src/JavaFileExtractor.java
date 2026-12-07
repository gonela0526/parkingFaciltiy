
import java.io.*;
import java.nio.file.*;
import java.util.stream.Stream;

public class JavaFileExtractor {

    public static void main(String[] args) {

        // Specify the package directory
        String packagePath = "src/com/sumanth/parkingfacility";

        // Output text file
        String outputFile = "extracted_java_files.txt";

        Path directory = Paths.get(packagePath);

        try (BufferedWriter writer = Files.newBufferedWriter(
                Paths.get(outputFile))) {

            // Find all Java files, including subpackages
            try (Stream<Path> files = Files.walk(directory)) {

                files.filter(path ->
                        Files.isRegularFile(path) &&
                                path.toString().endsWith(".java")
                ).forEach(path -> {

                    try {
                        // Write file name as a separator
                        writer.write("\n\n====================================\n");
                        writer.write("FILE: " + path.getFileName());
                        writer.write("\n====================================\n\n");

                        // Read and write Java source code
                        Files.lines(path).forEach(line -> {
                            try {
                                writer.write(line);
                                writer.newLine();
                            } catch (IOException e) {
                                throw new UncheckedIOException(e);
                            }
                        });

                    } catch (IOException e) {
                        throw new UncheckedIOException(e);
                    }
                });
            }

            System.out.println("Java files successfully extracted!");
            System.out.println("Output: " + outputFile);

        } catch (IOException | UncheckedIOException e) {
            e.printStackTrace();
        }
    }
}
