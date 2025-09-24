package org.iesvdm;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.BufferedReader;
import java.io.FileReader;

public class lecturaReader {
    public static void main(String[] args) {
        try {

            // Crea un FileReader 
            FileReader file = new FileReader("/home/juanjoseferreri/workspace/workspace/lambdas-streams/lambdas-streams/input.txt");

            // Wrapeas (envuelves) el FileReader en un BufferedReader
            BufferedReader input = new BufferedReader(file);

            // Lees la primera línea
            String line = input.readLine();

            while (line != null) {
                System.out.println(line);

                // Lee la siguiente línea
                line = input.readLine();
            }
            input.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
