package pl.wit.lab1;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PointTest {

    @Test
    void shiftX() {
        Point p1 = new Point(1, 2);
        p1.shiftX(10.5F);
        assertEquals(p1.getX(), 11.5F);
    }

    @Test
    void shiftY() {
        Point p1 = new Point(1, 2);
        p1.shiftY(10.5F);
        assertEquals(p1.getY(), 12.5F);
    }

    @Test
    void addCoordinates() {
        Point p1 = new Point(1, 2);
        p1.addCoordinates(1.5F, 2.5F);
        assertEquals(p1.getX(), 2.5F);
        assertEquals(p1.getY(), 4.5F);
    }

    @Test
    void substract() {
        Point p1 = new Point(1, 2);
        Point p2 = new Point(1, 1.5F);
        p1.substract(p2);
        assertEquals(p1.getX(), 0F);
        assertEquals(p1.getY(), 0.5F);
    }

    @Test
    void newPoint() {
        Point p1 = new Point(1, 2);
        Point p2 = p1.newPoint(1.2F, 1.5F);
        assertEquals(p2.getX(), 2.2F);
        assertEquals(p2.getY(), 3.5F);
    }


}