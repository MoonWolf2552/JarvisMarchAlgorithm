package org.example;

import lombok.SneakyThrows;

import java.io.*;
import java.util.*;

public class DataReader {

    @SneakyThrows
    public static Point[] readPoints(String filename) {
        BufferedReader br = new BufferedReader(new FileReader(filename));
        int n = Integer.parseInt(br.readLine());

        Point[] points = new Point[n];

        for (int i = 0; i < n; i++) {
            String[] parts = br.readLine().split(" ");
            int x = Integer.parseInt(parts[0]);
            int y = Integer.parseInt(parts[1]);
            points[i] = new Point(x, y);
        }

        br.close();

        return points;
    }
}
