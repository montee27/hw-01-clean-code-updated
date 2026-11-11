package org.example;

import com.opencsv.CSVReader;
import java.io.FileReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;

public class FileReading {

    public static List<String> parseAndFormatCSV(Reader reader) {
        List<String> o = new ArrayList<>();
        try (CSVReader r = new CSVReader(reader)) {
            int count = 0;



            String[] h = r.readNext();
            if (h == null) return o;


            String rowForm = "%-42s %-20s %-10s\n";
            o.add(String.format(rowForm, h[10], h[5], "Open_Status").trim());

            String[] r2;
            while ((r2 = r.readNext()) != null) {

                String y;
                if (Integer.parseInt(r2[5]) <= 1413)
                    y = "OPEN";
                else
                    y = "CLOSED";

                o.add(String.format(rowForm, r2[10], r2[5], y).trim());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return o;
    }

    public static void CSVFileReader(String f) {
        System.out.println("readByCSV\n");
        try (FileReader fr = new FileReader(f)) 
        
        {
            List<String> l = parseAndFormatCSV(fr);



            for (String l2 : l) {
                System.out.println(l2);            }
        } catch (Exception e) {
            e.printStackTrace();        }
    }

    public static void main(String[] args) {
        String p;
        CSVFileReader("src/main/resources/beach_data.csv");
    }
}