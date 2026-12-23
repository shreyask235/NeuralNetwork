package neuralnetwork;

public class Vector {

    private double[] values;

    public Vector(double[] value) {
        if (value == null) {
            throw new IllegalArgumentException("Vector values cannot be null");
        }

        values = new double[value.length];

        for (int i = 0; i < value.length; i++) {
            values[i] = value[i];
        }
    }

    public Vector(int size) {
        if(size < 0) {
            throw new IllegalArgumentException("Invalid Size");
        }

        values = new double[size];

        for(int i = 0; i < size; i++) {
            values[i] = 0;
        }
    }

    public double get(int index) {
        return values[index];
    }

    public int size() {
        return values.length;
    }

    public double magnitude() {
        double result = 0;

        for(double value : values) {
            result += Math.pow(value, 2);
        }

        return Math.sqrt(result);
    }

    public static Vector add(Vector a, Vector b) {
        double[] value = new double[a.size()];

        if(a.size() != b.size()) {
            throw new IllegalArgumentException("Vector dimensions do not match");
        }

        for (int i = 0; i < a.size(); i++) {
            value[i] = a.get(i) + b.get(i);
        }

        return new Vector(value);
    }

    public static Vector subtract(Vector a, Vector b) {
        double[] value = new double[a.size()];

        if(a.size() != b.size()) {
            throw new IllegalArgumentException("Vector dimensions do not match");
        }

        for (int i = 0; i < a.size(); i++) {
            value[i] = a.get(i) - b.get(i);
        }

        return new Vector(value);
    }

    public static Vector multiply(Vector a, Vector b) {
        double[] value = new double[a.size()];

        if(a.size() != b.size()) {
            throw new IllegalArgumentException("Vector dimensions do not match");
        }

        for (int i = 0; i < a.size(); i++) {
            value[i] = a.get(i) * b.get(i);
        }

        return new Vector(value);
    }

    public static double dot(Vector a, Vector b) {
        double result = 0;

        if(a.size() != b.size()) {
            throw new IllegalArgumentException("Vector dimensions do not match");
        }

        for (int i = 0; i < a.size(); i++) {
            result += a.get(i) * b.get(i);
        }

        return result;
    }

    public static Vector cross(Vector a, Vector b) {
        if(a.size() != b.size() || (a.size() != 3 && b.size() != 3)) {
            throw new IllegalArgumentException("Vector dimensions do not match");
        }

        double[] value = new double[a.size()];

        value[0] = (a.get(1)*b.get(2)) - (a.get(2)*b.get(1));
        value[1] = (a.get(2)*b.get(0)) - (a.get(0)*b.get(2));
        value[2] = (a.get(0)*b.get(1)) - (a.get(1)*b.get(0));

        return new Vector(value);
    }

    public Vector scale(double scalar) {
        int size = size();

        double[] value = new double[size];

        for(int i = 0; i < size; i++) {
            value[i] = scalar * values[i];
        }

        return new Vector(value);
    }

    public Vector normalize() {
        int size = size();
        double[] value = new double[size];

        double magnitude = magnitude();
        if(magnitude == 0) {
            throw new IllegalArgumentException("Cannot divide by 0!");
        }

        for(int i = 0 ; i < size; i++) {
            value[i] = values[i]/magnitude;
        }

        return new Vector(value);
    }

}
