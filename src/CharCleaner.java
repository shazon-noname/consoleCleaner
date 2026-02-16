import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class CharCleaner {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=========================================");
        System.out.println("      INVISIBLE CHARACTER CLEANER");
        System.out.println("=========================================");
        System.out.println("Drag and drop a file here and press Enter:");

        String inputPathLine = scanner.nextLine().trim().replace("\"", "");

        if (inputPathLine.isEmpty()) {
            System.out.println("No path provided. Press Enter to exit.");
            scanner.nextLine();
            return;
        }

        Path path = Paths.get(inputPathLine);

        if (!Files.exists(path)) {
            System.out.println("ERROR: File not found!");
            waitExit(scanner);
            return;
        }

        try {
            System.out.println("Reading file...");
            String content = Files.readString(path);

            System.out.println("CLEANING...");
            String noBadSpaces = content.replace('\u00A0', ' ');
            String cleaned = noBadSpaces.replaceAll("[\\t\\x00-\\x08\\x0B\\x0C\\x0E-\\x1F\\x7F\\u200B-\\u200D\\uFEFF]", "");

            System.out.println("SAVING...");

            String originalName = path.getFileName().toString();
            String cleanFileName = "Cleaned_" + originalName;
            Path outputPath = path.resolveSibling(cleanFileName);

            Files.writeString(outputPath, cleaned);

            System.out.println("-----------------------------------------");
            System.out.println("SUCCESS! Cleaned file saved as:");
            System.out.println(outputPath.toAbsolutePath());
            System.out.println("-----------------------------------------");
        } catch (IOException e) {
            System.out.println("Error reading/writing file: " + e.getMessage());
        }

        waitExit(scanner);
    }

    private static void waitExit(Scanner scanner) {
        System.out.println("\nPress Enter to exit...");
        scanner.nextLine();
    }
}