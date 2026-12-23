package neuralnetwork;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class VectorTest {

    @Test
    public void testMagnitudeZeroVector() {
        Vector zero = new Vector(5);

        double result = zero.magnitude();

        assertEquals(0, result);
    }

    @Test
    public void testMagnitudeNonZeroVector() {
        double[] value = {1, 1, 2};
        Vector vector = new Vector(value);

        double result1 = vector.magnitude();

        assertEquals(Math.sqrt(6), result1, 1e-9);
    }

    @Test
    public void testNormalizeZeroVector() {
        Vector zero = new Vector(5);

        assertThrows(IllegalArgumentException.class,
                ()->zero.normalize()
        );
    }

    @Test
    public void testAdd() {
        double[] value = {1, 2};
        double[] value1 = {3, 4};

        Vector a = new Vector(value);
        Vector b = new Vector(value1);
        Vector c = Vector.add(a, b);

        assertEquals(1, a.get(0));
        assertEquals(2, a.get(1));
        assertEquals(3, b.get(0));
        assertEquals(4, b.get(1));
        assertEquals(4, c.get(0));
        assertEquals(6, c.get(1));
        assertEquals(2, c.size());
    }

    @Test
    public void testAddDifferentDimensions() {
        double[] value = {1, 2};
        double[] value1 = {3, 4, 5};

        Vector a = new Vector(value);
        Vector b = new Vector(value1);

        assertThrows(IllegalArgumentException.class,
                ()-> Vector.add(a,b)
        );
    }

    @Test
    public void testSubtract() {
        double[] value = {1, 2};
        double[] value1 = {3, 4};

        Vector a = new Vector(value);
        Vector b = new Vector(value1);
        Vector c = Vector.subtract(a, b);

        assertEquals(1, a.get(0));
        assertEquals(2, a.get(1));
        assertEquals(3, b.get(0));
        assertEquals(4, b.get(1));
        assertEquals(-2, c.get(0));
        assertEquals(-2, c.get(1));
        assertEquals(2, c.size());
    }

    @Test
    public void testSubtractDifferentDimensions() {
        double[] value = {1, 2};
        double[] value1 = {3, 4, 5};

        Vector a = new Vector(value);
        Vector b = new Vector(value1);

        assertThrows(IllegalArgumentException.class,
                ()-> Vector.subtract(a,b)
        );
    }

    @Test
    public void testDotProduct() {
        double[] value = {1, 2, 3};
        double[] value1 = {4, 5, 6};

        Vector a = new Vector(value);
        Vector b = new Vector(value1);
        double result = Vector.dot(a, b);

        assertEquals(32, result);
    }

    @Test
    public void testDotProductDifferentDimensions() {
        double[] value = {1, 2};
        double[] value1 = {3, 4, 5};

        Vector a = new Vector(value);
        Vector b = new Vector(value1);

        assertThrows(IllegalArgumentException.class,
                ()-> Vector.dot(a,b)
        );
    }

    @Test
    public void testCrossProduct() {
        double[] value = {1, 2, 3};
        double[] value1 = {4, 5, 6};

        Vector a = new Vector(value);
        Vector b = new Vector(value1);

        Vector result = Vector.cross(a, b);

        assertEquals(-3, result.get(0));
        assertEquals(6, result.get(1));
        assertEquals(-3, result.get(2));

        assertEquals(1, a.get(0));
        assertEquals(4, b.get(0));
    }

    @Test
    public void testCrossProductDifferentDimensions() {
        Vector a = new Vector(new double[]{1, 2});
        Vector b = new Vector(new double[]{3, 4, 5});

        assertThrows(IllegalArgumentException.class,
                () -> Vector.cross(a, b)
        );
    }

    @Test
    public void testScale() {
        Vector a = new Vector(new double[]{1, 2, 3});

        Vector result = a.scale(2);

        assertEquals(2, result.get(0));
        assertEquals(4, result.get(1));
        assertEquals(6, result.get(2));

        assertEquals(1, a.get(0));
        assertEquals(2, a.get(1));
        assertEquals(3, a.get(2));
    }

}
