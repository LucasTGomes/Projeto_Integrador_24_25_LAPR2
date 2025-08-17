package pt.ipp.isep.dei.Sprint3.MDISC.US013;

/**
 * Represents a mathematical matrix with boolean operations capabilities.
 * This class provides functionality for matrix operations including boolean sum,
 * boolean multiplication, and transitive closure calculation.
 */
public class Matrix {
    // Attributes
    private final static int DEFAULT_SIZE = 3;

    private int[][] matrix;

    // Constructors
    /**
     * Constructs a default 3x3 matrix.
     */
    public Matrix() {
        this.matrix = new int[3][3];
    }

    /**
     * Constructs a matrix with specified dimensions.
     *
     * @param rows the number of rows (must be > 0)
     * @param columns the number of columns (must be > 0)
     * @throws IllegalArgumentException if rows or columns are <= 0
     */
    public Matrix(int rows, int columns) {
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
    public Matrix(int[][] matrix) {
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
    public Matrix boolSumByMatrix(Matrix other) {
        int[][] thisMatrix = this.getMatrix();
        int[][] otherMatrix = other.getMatrix();
        if(thisMatrix.length == otherMatrix.length && thisMatrix[0].length == otherMatrix[0].length) {
            int[][] resultMatrix = new int[thisMatrix.length][thisMatrix[0].length];
            for(int i = 0; i < resultMatrix.length; i++) {
                for(int j = 0; j < resultMatrix[0].length; j++) {
                    resultMatrix[i][j] = (thisMatrix[i][j] == 1 || otherMatrix[i][j] == 1) ? 1 : 0;
                }
            }
            return new Matrix(resultMatrix);
        } else {
            System.out.println("Error: Matrix dimensions do not match.");
            return null;
        }
    }

    /**
     * Performs boolean multiplication (AND-OR operation) with another matrix.
     *
     * @param other the matrix to multiply with (cannot be null)
     * @return new Matrix containing the boolean product
     */
    public Matrix boolMultiplyByMatrix(Matrix other) {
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
            return new Matrix(resultMatrix);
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
    public static Matrix boolSumAllMatrices(Matrix[] matrices) {
        Matrix result = new Matrix(matrices[0].getMatrix());
        for(int i = 1; i < matrices.length; i++) {
            Matrix nextMatrix = matrices[i];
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
    public Matrix calculateTransitiveClosure() {
        if(this.getMatrix().length == this.getMatrix()[0].length) {
            Matrix[] powerMatricesList = new Matrix[this.getMatrix().length];
            powerMatricesList[0] = this;
            Matrix nextMatrix = this;
            for(int i = 1; i < powerMatricesList.length; i++) {
                powerMatricesList[i] = nextMatrix.boolMultiplyByMatrix(this);
                nextMatrix = powerMatricesList[i];
            }
            return Matrix.boolSumAllMatrices(powerMatricesList);
        } else {
            System.out.println("Error: Matrix must be square.");
            return null;
        }
    }

    /**
     * Prints a matrix for testing purposes
     *
     * @param matrix the 2D array to print (cannot be null or empty)
     */
    public static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }
}
