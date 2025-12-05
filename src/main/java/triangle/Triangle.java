package triangle;

public class Triangle {

    public enum TriangleType {
        INVALID, EQUILATERAL, ISOSCELES, SCALENE
    }

    public static TriangleType classify(int a, int b, int c) {
        // 1. Check invalid input
        if (a <= 0 || b <= 0 || c <= 0) {
            return TriangleType.INVALID;
        }
        // 2. Check violate triangle inequality
        if (a + b <= c || a + c <= b || b + c <= a) {
            return TriangleType.INVALID;
        }

        // 3. Valid triangle
        if (a == b && b == c) {
            return TriangleType.EQUILATERAL;
        }
        if (a == b || a == c || b == c) {
            return TriangleType.ISOSCELES;
        }
        return TriangleType.SCALENE;
    }
}
