package org.example;

import java.io.FileReader;
import java.util.Arrays;

import com.opencsv.CSVReader;


public class FileReading {

    public static void CSVFileReader(String filePath) {

        System.out.println("readByCSV\n");

        try {
            CSVReader csvr = new CSVReader(new FileReader(filePath));

            String[] header_row = csvr.readNext(); // skip the header
            String beach_name_header = header_row[10];
            String result_amount_header = header_row[5];
            String open_status_header = "Open_Status";

            String[] row;


            System.out.println(beach_name_header + "\t" + result_amount_header + "\t" + open_status_header);
            while ((row = csvr.readNext()) != null) {
                String beach_name = row[10];
                String water_results = row[5];

                System.out.print(beach_name + "\t" + water_results);
                if (Integer.parseInt(water_results) < 30000)
                    System.out.print("\t" + "OPEN");
                else
                    System.out.print("\t" + "CLOSED");
                System.out.println();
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
