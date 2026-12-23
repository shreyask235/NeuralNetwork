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

}
