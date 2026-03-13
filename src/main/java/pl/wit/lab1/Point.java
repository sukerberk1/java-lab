package pl.wit.lab1;

public class Point {
    private float x;
    private float y;

    public Point(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public void shiftX(float xOffset) {
        x += xOffset;
    }

    public void shiftY(float yOffset) {
        y += yOffset;
    }

    public void addCoordinates(float x, float y) {
        this.shiftX(x);
        this.shiftY(y);
    }

    public void substract(Point pt) {
        this.shiftX(-pt.x);
        this.shiftY(-pt.y);
    }

    // Nie wiem czy to jest okej, nie rozumiem polecenia
    public Point newPoint(float x, float y) {
        Point newPoint = new Point(this.x, this.y);
        newPoint.addCoordinates(x, y);
        return newPoint;
    }

    public float getX() {
        return x;
    }

    public void setX(float x) {
        this.x = x;
    }

    public float getY() {
        return y;
    }

    public void setY(float y) {
        this.y = y;
    }
}
