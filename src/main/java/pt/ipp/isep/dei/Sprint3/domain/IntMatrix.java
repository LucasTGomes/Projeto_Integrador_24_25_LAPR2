package pt.ipp.isep.dei.Sprint3.domain;

import java.io.Serializable;

/**
 * Represents a mathematical matrix with boolean operations capabilities.
 * This class provides functionality for matrix operations including boolean sum,
 * boolean multiplication, and transitive closure calculation.
 */
public class IntMatrix implements Serializable {
    // Attributes
    private final static int DEFAULT_SIZE = 3;

    private int[][] matrix;

    // Constructors
    /**
     * Constructs a default 3x3 matrix.
     */
    public IntMatrix() {
        this.matrix = new int[3][3];
    }

    /**
     * Constructs a matrix with specified dimensions.
     *
     * @param rows the number of rows (must be > 0)
     * @param columns the number of columns (must be > 0)
     * @throws IllegalArgumentException if rows or columns are <= 0
     */
    public IntMatrix(int rows, int columns) {
        if(rows > 0 && columns > 0) {
            this.matrix = new int[rows][columns];
        } else {
            System.out.println("Error: number of rows and number of columns must be greater than zero.");
        }
    }

    /**
     * Constructs a matrix from a 2D array.
     *
     * @param matrix the 2D array to copy (cannot be null or empty)
     * @throws IllegalArgumentException if matrix is null, empty, or jagged
     */
    public IntMatrix(int[][] matrix) {
        if(matrix != null && matrix.length > 0 && matrix[0].length > 0) {
            this.matrix = new int[matrix.length][matrix[0].length];
            for(int i = 0; i < matrix.length; i++) {
                for(int j = 0; j < matrix[0].length; j++) {
                    this.matrix[i][j] = matrix[i][j];
                }
            }
        } else {
            System.out.println("Error: matrix cannot be null.");
        }
    }

    // Methods
    /**
     * Gets the value at a specific matrix entry.
     *
     * @param row the row index (0-based)
     * @param column the column index (0-based)
     * @return the value at the specified position
     */
    public int getEntry(int row, int column) {
        return matrix[row][column];
    }

    public boolean setEntry(int row, int column, int value) {
        if(row >= 0 && column >= 0) {
            matrix[row][column] = value;
            return true;
        }
        return false;
    }

    /**
     * Gets the number of rows (size) of the matrix.
     *
     * @return the number of rows in the matrix
     */
    public int size() {
        return matrix.length;
    }

    public int[][] getMatrix() {
        return this.matrix;
    }

    /**
     * Performs boolean sum (OR operation) with another matrix.
     *
     * @param other the matrix to sum with (cannot be null)
     * @return new Matrix containing the boolean sum
     * @throws IllegalArgumentException if matrices have different dimensions
     */
    public IntMatrix boolSumByMatrix(IntMatrix other) {
        int[][] thisMatrix = this.getMatrix();
        int[][] otherMatrix = other.getMatrix();
        if(thisMatrix.length == otherMatrix.length && thisMatrix[0].length == otherMatrix[0].length) {
            int[][] resultMatrix = new int[thisMatrix.length][thisMatrix[0].length];
            for(int i = 0; i < resultMatrix.length; i++) {
                for(int j = 0; j < resultMatrix[0].length; j++) {
                    resultMatrix[i][j] = (thisMatrix[i][j] == 1 || otherMatrix[i][j] == 1) ? 1 : 0;
                }
            }
            return new IntMatrix(resultMatrix);
        } else {
            return null;
        }
    }

    /**
     * Performs boolean multiplication (AND-OR operation) with another matrix.
     *
     * @param other the matrix to multiply with (cannot be null)
     * @return new Matrix containing the boolean product
     */
    public IntMatrix boolMultiplyByMatrix(IntMatrix other) {
        int[][] thisMatrix = this.getMatrix();
        int[][] otherMatrix = other.getMatrix();
        if(thisMatrix[0].length == otherMatrix.length) {
            int[][] resultMatrix = new int[thisMatrix.length][otherMatrix[0].length];
            for(int i = 0; i < resultMatrix.length; i++) {
                for(int j = 0; j < resultMatrix[0].length; j++) {
                    resultMatrix[i][j] = 0;
                    for(int k = 0; k < thisMatrix[0].length && resultMatrix[i][j] == 0; k++) {
                        if(thisMatrix[i][k] == 1 && otherMatrix[k][j] == 1) {
                            resultMatrix[i][j] = 1;
                        };
                    }
                }
            }
            return new IntMatrix(resultMatrix);
        } else {
            return null;
        }
    }

    /**
     * Computes the boolean sum of an array of matrices.
     *
     * @param matrices the array of matrices to sum (cannot be null or empty)
     * @return new Matrix containing the boolean sum
     */
    public static IntMatrix boolSumAllMatrices(IntMatrix[] matrices) {
        IntMatrix result = new IntMatrix(matrices[0].getMatrix());
        for(int i = 1; i < matrices.length; i++) {
            IntMatrix nextMatrix = matrices[i];
            result = result.boolSumByMatrix(nextMatrix);
            if(result == null) {
                return null;
            }
        }
        return result;
    }

    /**
     * Calculates the transitive closure of the matrix using Warshall's algorithm.
     * The matrix must be square (n x n).
     *
     * @return new Matrix containing the transitive closure
     * @throws IllegalStateException if matrix is not square
     */
    public IntMatrix calculateTransitiveClosure() {
        if(this.getMatrix().length == this.getMatrix()[0].length) {
            IntMatrix[] powerMatricesList = new IntMatrix[this.getMatrix().length];
            powerMatricesList[0] = this;
            IntMatrix nextMatrix = this;
            for(int i = 1; i < powerMatricesList.length; i++) {
                powerMatricesList[i] = nextMatrix.boolMultiplyByMatrix(this);
                nextMatrix = powerMatricesList[i];
            }
            return IntMatrix.boolSumAllMatrices(powerMatricesList);
        } else {
            return null;
        }
    }
}
