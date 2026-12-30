package BaiThucHanhTuan10;

public class Triangle extends Shape {
    private int base;
    private int height;

    public Triangle(String color, int base, int height) {
        super(color);
        this.base = base;
        this.height = height;
    }

    @Override
    public double getArea() {
        return base * height / 2.0;
    }

    @Override
    public String toString() {
        return super.toString()
                + ", Base: " + base
                + ", Height: " + height
                + ", Area: " + getArea();
    }
}
