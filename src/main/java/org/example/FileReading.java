package org.example;

import java.io.FileReader;
import java.util.Arrays;

import com.opencsv.CSVReader;


public class FileReading {
    public static void CSVFileReader(String filePath) {

        System.out.println("readByCSV\n");

        try {
            CSVReader csvr = new CSVReader(new FileReader(filePath));

            String[] line;

            line = csvr.readNext();
            while (line != null) {
                System.out.println(Arrays.toString(line));
                line = csvr.readNext();
            }
            csvr.close();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {

        CSVFileReader("src/main/resources/beach_data.csv");

    }
}
