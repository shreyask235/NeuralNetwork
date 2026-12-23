package neuralnetwork;

public class Matrix {

    private Vector[] rows;

    public Matrix(int rowS, int colS) {
        if (rowS <= 0 || colS <= 0) {
            throw new IllegalArgumentException("Matrix dimensions must be positive");
        }

        rows = new Vector[rowS];

        for (int i = 0; i < rowS; i++) {
            rows[i] = new Vector(colS);
        }
    }

    public Matrix(double[][] values) {
        if (values == null || values.length == 0 || values[0] == null || values[0].length == 0) {
            throw new IllegalArgumentException("Invalid matrix values");
        }

        rows = new Vector[values.length];

        int colS = values[0].length;

        for (int i = 0; i < values.length; i++) {
            if (values[i] == null || values[i].length != colS) {
                throw new IllegalArgumentException("Matrix rows must have equal lengths");
            }

            rows[i] = new Vector(values[i]);
        }
    }

    public int rowCount() {
        return rows.length;
    }

    public int colCount() {
        return rows[0].size();
    }

    public double get(int row, int col) {
        return rows[row].get(col);
    }

    public Vector getColumn(int col) {
        if (col < 0 || col >= colCount()) {
            throw new IllegalArgumentException("Invalid column index");
        }

        double[] value = new double[rowCount()];

        for(int i = 0; i < rowCount(); i++) {
            value[i] = rows[i].get(col);
        }

        return new Vector(value);
    }

    public static Matrix add(Matrix A, Matrix B) {
        if (A == null || B == null) {
            throw new IllegalArgumentException("Matrices cannot be null");
        }

        if(A.rowCount() != B.rowCount() || A.colCount() != B.colCount()) {
            throw new IllegalArgumentException("Matrix Dimensions do not match!");
        }

        int row = A.rowCount();
        int col = A.colCount();
        double[][] values = new double[row][col];

        for(int i = 0; i < row; i++) {
            for(int j = 0; j < col; j++) {
                values[i][j] = A.get(i,j) + B.get(i,j);
            }
        }

        return new Matrix(values);
    }

    public static Matrix addScalar(Matrix A, int scalar) {
        if (A == null) {
            throw new IllegalArgumentException("Matrix cannot be null");
        }

        int row = A.rowCount();
        int col = A.colCount();
        double[][] values = new double[row][col];

        for(int i = 0; i < row; i++) {
            for(int j = 0; j < col; j++) {
                values[i][j] = A.get(i,j) + scalar;
            }
        }

        return new Matrix(values);
    }

    public static Matrix subtract(Matrix A, Matrix B) {
        if (A == null || B == null) {
            throw new IllegalArgumentException("Matrices cannot be null");
        }

        if(A.rowCount() != B.rowCount() || A.colCount() != B.colCount()) {
            throw new IllegalArgumentException("Matrix Dimensions do not match!");
        }

        int row = A.rowCount();
        int col = A.colCount();
        double[][] values = new double[row][col];

        for(int i = 0; i < row; i++) {
            for(int j = 0; j < col; j++) {
                values[i][j] = A.get(i,j) - B.get(i,j);
            }
        }

        return new Matrix(values);
    }

    public static Matrix subtractScalar(Matrix A, int scalar) {
        if (A == null) {
            throw new IllegalArgumentException("Matrix cannot be null");
        }

        int row = A.rowCount();
        int col = A.colCount();
        double[][] values = new double[row][col];

        for(int i = 0; i < row; i++) {
            for(int j = 0; j < col; j++) {
                values[i][j] = A.get(i,j) - scalar;
            }
        }

        return new Matrix(values);
    }

    public static Matrix subtractScalar(int scalar, Matrix A) {
        if (A == null) {
            throw new IllegalArgumentException("Matrix cannot be null");
        }

        int row = A.rowCount();
        int col = A.colCount();
        double[][] values = new double[row][col];

        for(int i = 0; i < row; i++) {
            for(int j = 0; j < col; j++) {
                values[i][j] = scalar - A.get(i,j);
            }
        }

        return new Matrix(values);
    }

    public static Vector multiplyVector(Matrix W, Vector x) {
        if (W == null || x == null) {
            throw new IllegalArgumentException("Matrix and vector cannot be null");
        }

        if(W.colCount() != x.size()) {
            throw new IllegalArgumentException("Dimensions do not match!");
        }

        double[] value = new double[W.rowCount()];

        for(int i = 0; i < W.rowCount(); i++) {
            Vector row = W.rows[i];
            value[i] = Vector.dot(row, x);
        }

        return new Vector(value);
    }

    public static Matrix multiply(Matrix A, Matrix B) {
        if (A == null || B == null) {
            throw new IllegalArgumentException("Matrices cannot be null");
        }

        if(A.colCount() != B.rowCount()) {
            throw new IllegalArgumentException("Matrix Dimensions do not match!");
        }

        double[][] values = new double[A.rowCount()][B.colCount()];

        for(int i = 0; i < A.rowCount(); i++) {
            Vector row = A.rows[i];

            for(int j = 0; j < B.colCount(); j++) {
                values[i][j] = Vector.dot(row, B.getColumn(j));
            }
        }

        return new Matrix(values);
    }

    public static Matrix elementWiseMultiply(Matrix A, Matrix B) {
        if (A == null || B == null) {
            throw new IllegalArgumentException("Matrices cannot be null");
        }

        if(A.rowCount() != B.rowCount() || A.colCount() != B.colCount()) {
            throw new IllegalArgumentException("Matrix Dimensions do not match!");
        }

        int row = A.rowCount();
        int col = A.colCount();
        double[][] values = new double[row][col];

        for(int i = 0; i < row; i++) {
            for(int j = 0; j < col; j++) {
                values[i][j] = A.get(i,j) * B.get(i,j);
            }
        }

        return new Matrix(values);
    }

    public static Matrix multiplyScalar(Matrix A, int scalar) {
        if (A == null) {
            throw new IllegalArgumentException("Matrix cannot be null");
        }

        int row = A.rowCount();
        int col = A.colCount();
        double[][] values = new double[row][col];

        for(int i = 0; i < row; i++) {
            for(int j = 0; j < col; j++) {
                values[i][j] = A.get(i,j) * scalar;
            }
        }

        return new Matrix(values);
    }

    public Matrix scale(double scalar) {
        double[][] values = new double[rows.length][rows[0].size()];

        for(int i = 0; i < rowCount(); i++) {
            for(int j = 0; j < colCount(); j++) {
                values[i][j] = scalar * rows[i].get(j);
            }
        }

        return new Matrix(values);
    }

    public Matrix transpose() {
        double[][] value = new double[colCount()][rowCount()];

        for(int i = 0; i < rowCount(); i++) {
            for(int j = 0; j < colCount(); j++) {
                value[j][i] = rows[i].get(j);
            }
        }

        return new Matrix(value);
    }
}