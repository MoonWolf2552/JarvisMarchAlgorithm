package org.example;

import lombok.SneakyThrows;

import java.io.*;
import java.util.*;

public class DataGenerator {

    @SneakyThrows
    public static void generate(int datasets) {
        Random rand = new Random();

        int minSize = 100;
        int maxSize = 10000;

        for (int i = 1; i <= datasets; i++) {
            int size = minSize + rand.nextInt(maxSize - minSize + 1);

            FileWriter writer = new FileWriter("src/main/java/org/example/datasets/dataset_" + i + ".txt");
            writer.write(size + "\n");

            for (int j = 0; j < size; j++) {
                int x = rand.nextInt(10000);
                int y = rand.nextInt(10000);
                writer.write(x + " " + y + "\n");
            }

            writer.close();
        }

        System.out.println("Данные сгенерированы.");
    }
}
