package org.example.genFakeData;

import com.github.javafaker.Faker;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Locale;

public class GenerateFakeData {
    public static void main(String[] args) {
        Faker faker = new Faker(new Locale("ru"));
        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter("fake_data.txt"))) {
            for (int i = 0; i < 50; i++) {
                String line = String.format("%s,%s,%d",
                        faker.name().fullName(),
                        faker.idNumber().valid(),
                        (i % 20 != 0) ? faker.number().numberBetween(18, 80) : 0);
                if (i % 10 == 0) {
                    line = line.replace("-","");
                }
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException ignored) {}
    }
}
