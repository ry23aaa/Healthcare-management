package util;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class CSVReader {

    public static List<String[]> read(String filePath) {

        List<String[]> rows = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {

            String line;
            br.readLine(); // skip header row

            while ((line = br.readLine()) != null) {
                rows.add(line.split(","));
            }

        } catch (Exception e) {
            System.out.println("Error reading file: " + filePath);
        }

        return rows;
    }
}
