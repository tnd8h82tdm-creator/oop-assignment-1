package models;

import java.util.ArrayList;
import java.util.List;

public class Shape {
    // container of Points (e.g. ArrayList<Point>)
    private final List<Point> points = new ArrayList<>();

    // addPoint(Point) - adds to the container
    public void addPoint(Point point){
        points.add(point);
    }
    // calculatePerimeter()
    public double calculatePerimeter(){
        int n = points.size();
        if (n<2){
            return 0.0;
        }
        double perimeter= 0.0;
        for (int i= 0; i<n; i++){
            Point current = points.get(i);
            Point next = points.get((i+1)%n);
            perimeter +=current.distance(next);
        }
        return perimeter ;
    }

    // getAverageSide()
    public double getAverageSide() {
        int n = points.size();
        if (n < 2) {
            return 0.0;
        }
        return calculatePerimeter() / n;
    }

    // getLongestSide()
    public double getLongest() {
        int n = points.size();
        if (n < 2) {
            return 0.0;
        }
        double max = 0.0;
        for (int i = 0; i < n; i++) {
            double side = points.get(i).distance(points.get((i + 1) % n));
            if (side > max) {
                max = side;
            }
        }
        return max;
    }
}


