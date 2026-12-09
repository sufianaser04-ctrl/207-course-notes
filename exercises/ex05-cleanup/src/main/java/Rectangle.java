/** Represents a two-dimensional rectangle with a width and height. */
public class Rectangle {
    private double width;
    private double height;

    /**
     * Creates a rectangle with the given width and height.
     *
     * @param width the width of the rectangle
     * @param height the height of the rectangle
     */
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    /**
     * Returns the area of this rectangle.
     *
     * @return the product of width and height
     */
    public double area() {
        return width * height;
    }

    /**
     * Scales the rectangle by the given factor.
     *
     * @param factor the multiplier for width and height
     */
    public void scale(double factor) {
        width = width * factor;
        height = height * factor;
    }

    /**
     * Returns whether this rectangle is strictly larger than another.
     *
     * @param other the rectangle to compare against
     * @return true if this rectangle has a greater area than {@code other}
     */
    public boolean isLargerThan(Rectangle other) {
        if (area() > other.area()) {
            return true;
        } else {
            return false;
        }
    }
}
