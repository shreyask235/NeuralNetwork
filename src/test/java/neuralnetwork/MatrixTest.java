package neuralnetwork;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MatrixTest {

    @Test
    public void testConstructorDimensions() {
        Matrix A = new Matrix(2, 3);

        assertEquals(2, A.rowCount());
        assertEquals(3, A.colCount());
        assertEquals(0, A.get(0, 0));
        assertEquals(0, A.get(1, 2));
    }

    @Test
    public void testInvalidConstructorDimensions() {
        assertThrows(IllegalArgumentException.class, () -> new Matrix(0, 3));
        assertThrows(IllegalArgumentException.class, () -> new Matrix(3, 0));
        assertThrows(IllegalArgumentException.class, () -> new Matrix(-2, 3));
        assertThrows(IllegalArgumentException.class, () -> new Matrix(2, -3));
    }

    @Test
    public void testArrayConstructor() {
        double[][] values = {
                {1, 2, 3},
                {4, 5, 6}
        };

        Matrix A = new Matrix(values);

        assertEquals(2, A.rowCount());
        assertEquals(3, A.colCount());
        assertEquals(1, A.get(0, 0));
        assertEquals(6, A.get(1, 2));

        values[0][0] = 99;
        assertEquals(1, A.get(0, 0));
    }

    @Test
    public void testInvalidArrayConstructor() {
        assertThrows(IllegalArgumentException.class, () -> new Matrix(null));
        assertThrows(IllegalArgumentException.class, () -> new Matrix(new double[][]{}));
        assertThrows(IllegalArgumentException.class, () -> new Matrix(new double[][]{{}}));
        assertThrows(IllegalArgumentException.class, () -> new Matrix(new double[][]{{1, 2}, {3}}));
        assertThrows(IllegalArgumentException.class, () -> new Matrix(new double[][]{{1, 2}, null}));
    }

    @Test
    public void testGetColumn() {
        Matrix A = new Matrix(new double[][]{
                {1, 2, 3},
                {4, 5, 6}
        });

        Vector col0 = A.getColumn(0);
        Vector col1 = A.getColumn(1);
        Vector col2 = A.getColumn(2);

        assertEquals(2, col0.size());
        assertEquals(1, col0.get(0));
        assertEquals(4, col0.get(1));

        assertEquals(2, col1.get(0));
        assertEquals(5, col1.get(1));

        assertEquals(3, col2.get(0));
        assertEquals(6, col2.get(1));
    }

    @Test
    public void testGetColumnInvalidIndex() {
        Matrix A = new Matrix(2, 3);

        assertThrows(IllegalArgumentException.class, () -> A.getColumn(-1));
        assertThrows(IllegalArgumentException.class, () -> A.getColumn(3));
    }

    @Test
    public void testAdd() {
        Matrix A = new Matrix(new double[][]{{1, 2}, {3, 4}});
        Matrix B = new Matrix(new double[][]{{5, 6}, {7, 8}});

        Matrix result = Matrix.add(A, B);

        assertEquals(6, result.get(0, 0));
        assertEquals(8, result.get(0, 1));
        assertEquals(10, result.get(1, 0));
        assertEquals(12, result.get(1, 1));

        assertEquals(1, A.get(0, 0));
        assertEquals(5, B.get(0, 0));
    }

    @Test
    public void testAddDifferentDimensions() {
        Matrix A = new Matrix(2, 3);
        Matrix B = new Matrix(3, 2);

        assertThrows(IllegalArgumentException.class, () -> Matrix.add(A, B));
    }

    @Test
    public void testSubtract() {
        Matrix A = new Matrix(new double[][]{{5, 6}, {7, 8}});
        Matrix B = new Matrix(new double[][]{{1, 2}, {3, 4}});

        Matrix result = Matrix.subtract(A, B);

        assertEquals(4, result.get(0, 0));
        assertEquals(4, result.get(0, 1));
        assertEquals(4, result.get(1, 0));
        assertEquals(4, result.get(1, 1));

        assertEquals(5, A.get(0, 0));
        assertEquals(1, B.get(0, 0));
    }

    @Test
    public void testSubtractDifferentDimensions() {
        Matrix A = new Matrix(2, 3);
        Matrix B = new Matrix(3, 2);

        assertThrows(IllegalArgumentException.class, () -> Matrix.subtract(A, B));
    }

    @Test
    public void testMultiply() {
        Matrix A = new Matrix(new double[][]{
                {1, 2, 3},
                {4, 5, 6}
        });

        Matrix B = new Matrix(new double[][]{
                {7, 8},
                {9, 10},
                {11, 12}
        });

        Matrix result = Matrix.multiply(A, B);

        assertEquals(2, result.rowCount());
        assertEquals(2, result.colCount());

        assertEquals(58, result.get(0, 0));
        assertEquals(64, result.get(0, 1));
        assertEquals(139, result.get(1, 0));
        assertEquals(154, result.get(1, 1));
    }

    @Test
    public void testMultiplyIncompatibleDimensions() {
        Matrix A = new Matrix(2, 3);
        Matrix B = new Matrix(2, 2);

        assertThrows(IllegalArgumentException.class, () -> Matrix.multiply(A, B));
    }

    @Test
    public void testMultiplyVectorIncompatibleDimensions() {
        double[][] value = {
                {1, 2, 3},
                {4, 5, 6}
        };

        double[] values = {1, 2, 3, 4};

        Matrix W = new Matrix(value);
        Vector x = new Vector(values);

        assertThrows(IllegalArgumentException.class, ()->Matrix.multiplyVector(W,x));
    }

    @Test
    public void testMultiplyVector() {
        double[][] values = {
                {1, 2, 3},
                {4, 5, 6}
        };

        Matrix W = new Matrix(values);

        Vector x = new Vector(new double[]{1, 1, 1});

        Vector result = Matrix.multiplyVector(W, x);

        assertEquals(2, result.size());
        assertEquals(6, result.get(0));
        assertEquals(15, result.get(1));

    }

    @Test
    public void testElementWiseMultiply() {
        Matrix A = new Matrix(new double[][]{
                {1, 2},
                {3, 4}
        });

        Matrix B = new Matrix(new double[][]{
                {5, 6},
                {7, 8}
        });

        Matrix result = Matrix.elementWiseMultiply(A, B);

        assertEquals(5, result.get(0, 0));
        assertEquals(12, result.get(0, 1));
        assertEquals(21, result.get(1, 0));
        assertEquals(32, result.get(1, 1));
    }

    @Test
    public void testElementWiseMultiplyIncompatibleDimensions() {
        Matrix A = new Matrix(2, 3);
        Matrix B = new Matrix(3, 2);

        assertThrows(
                IllegalArgumentException.class,
                () -> Matrix.elementWiseMultiply(A, B)
        );
    }

    @Test
    public void testElementWiseMultiplyDoesNotModifyOriginalMatrices() {
        Matrix A = new Matrix(new double[][]{
                {1, 2},
                {3, 4}
        });

        Matrix B = new Matrix(new double[][]{
                {5, 6},
                {7, 8}
        });

        Matrix.elementWiseMultiply(A, B);

        assertEquals(1, A.get(0, 0));
        assertEquals(4, A.get(1, 1));

        assertEquals(5, B.get(0, 0));
        assertEquals(8, B.get(1, 1));
    }


    @Test
    public void testScale() {
        Matrix A = new Matrix(new double[][]{{1, 2}, {3, 4}});

        Matrix result = A.scale(2);

        assertEquals(2, result.get(0, 0));
        assertEquals(4, result.get(0, 1));
        assertEquals(6, result.get(1, 0));
        assertEquals(8, result.get(1, 1));

        assertEquals(1, A.get(0, 0));
    }

    @Test
    public void testScaleByZero() {
        Matrix A = new Matrix(new double[][]{{1, 2}, {3, 4}});

        Matrix result = A.scale(0);

        assertEquals(0, result.get(0, 0));
        assertEquals(0, result.get(0, 1));
        assertEquals(0, result.get(1, 0));
        assertEquals(0, result.get(1, 1));
    }

    @Test
    public void testTranspose() {
        Matrix A = new Matrix(new double[][]{
                {1, 2, 3},
                {4, 5, 6}
        });

        Matrix result = A.transpose();

        assertEquals(3, result.rowCount());
        assertEquals(2, result.colCount());

        assertEquals(1, result.get(0, 0));
        assertEquals(4, result.get(0, 1));
        assertEquals(2, result.get(1, 0));
        assertEquals(5, result.get(1, 1));
        assertEquals(3, result.get(2, 0));
        assertEquals(6, result.get(2, 1));

        assertEquals(2, A.get(0, 1));
    }
}