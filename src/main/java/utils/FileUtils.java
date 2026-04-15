package utils;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public class FileUtils {

    public static void writeDataToTextFile(String fileName,
                                           List<Map<String, String>> data) throws IOException {

        String filePath = "target/" + fileName;

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {

            writer.write("=== PRODUCTOS DE LA GRID ===");
            writer.newLine();
            writer.write("========================================");
            writer.newLine();

            for (Map<String, String> product : data) {
                writer.write("Title : " + product.get("title"));
                writer.newLine();
                writer.write("Price : " + product.get("price"));
                writer.newLine();
                writer.write("Link  : " + product.get("link"));
                writer.newLine();
                writer.write("----------------------------------------");
                writer.newLine();
            }

            System.out.println("Archivo generado en: " + filePath);
        }
    }
}

