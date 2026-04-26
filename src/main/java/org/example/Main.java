package org.example;

import lombok.SneakyThrows;

import java.io.*;
import java.util.*;

public class Main {

    @SneakyThrows
    public static void main(String[] args) {
//        DataGenerator.generate(100);

        BufferedWriter bw = new BufferedWriter(new FileWriter("src/main/java/org/example/results.csv"));

        // Заголовок CSV
        bw.write("dataset,size,time_ns,iterations\n");
        for (int i = 1; i <= 100; i++) {

            Point[] points = DataReader.readPoints("src/main/java/org/example/datasets/dataset_" + i + ".txt");

            // Сброс счётчика
            JarvisMarch.iterationCount = 0;

            // ⏱ старт времени (только алгоритм!)
            long start = System.nanoTime();

            List<Point> hull = JarvisMarch.convexHull(points);

            long end = System.nanoTime();

            long time = end - start;
            long iterations = JarvisMarch.iterationCount;

            System.out.println("Dataset " + i +
                    " | n=" + points.length +
                    " | time(ns)=" + time +
                    " | iterations=" + iterations);

            bw.write(i + "," + points.length + "," + time + "," + iterations + "\n");
        }

        bw.close();
        System.out.println("Результаты записаны в results.csv");
    }
}