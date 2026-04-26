package org.example;

import java.util.*;

public class JarvisMarch {

    // Счётчик количества вызовов (итераций) функции orientation
    public static long iterationCount = 0;

    // Функция для определения ориентации трёх точек (p, q, r)
    // Возвращает:
    // 0 -> точки коллинеарны (лежат на одной прямой)
    // 1 -> поворот по часовой стрелке
    // 2 -> поворот против часовой стрелки
    public static int orientation(Point p, Point q, Point r) {
        iterationCount++; // увеличиваем счётчик итераций

        // Вычисление векторного произведения
        int val = (q.y - p.y) * (r.x - q.x) -
                (q.x - p.x) * (r.y - q.y);

        // Если значение равно 0 — точки лежат на одной линии
        if (val == 0) return 0;

        // Если значение положительное — по часовой стрелке, иначе против
        return (val > 0) ? 1 : 2;
    }

    // Основной метод алгоритма Джарвиса (Jarvis March / Gift Wrapping)
    // Строит выпуклую оболочку множества точек
    public static List<Point> convexHull(Point[] points) {

        int n = points.length;

        // Выпуклая оболочка невозможна, если точек меньше 3
        if (n < 3) return new ArrayList<>();

        // Список точек выпуклой оболочки
        List<Point> hull = new ArrayList<>();

        // Поиск самой левой точки (начальной точки оболочки)
        int leftmost = 0;
        for (int i = 1; i < n; i++) {
            if (points[i].x < points[leftmost].x)
                leftmost = i;
        }

        // p — текущая точка оболочки
        int p = leftmost;
        int q; // кандидат на следующую точку

        // Строим оболочку, обходя точки
        do {
            // Добавляем текущую точку в оболочку
            hull.add(points[p]);

            // Предполагаем, что следующая точка — следующая по индексу
            q = (p + 1) % n;

            // Проверяем все точки, чтобы найти самую "левую" относительно p
            for (int i = 0; i < n; i++) {

                // Если точка i образует более "левый" поворот,
                // чем текущий кандидат q — обновляем q
                if (orientation(points[p], points[i], points[q]) == 2) {
                    q = i;
                }
            }

            // Переходим к следующей точке оболочки
            p = q;

        } while (p != leftmost); // пока не вернулись в начальную точку

        // Возвращаем список точек выпуклой оболочки
        return hull;
    }
}