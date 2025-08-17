package pt.ipp.isep.dei.Sprint3.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class IntMatrixTest {

    @Test
    public void testDefaultConstructor() {
        IntMatrix matrix = new IntMatrix();
        assertEquals(3, matrix.size());
        assertEquals(3, matrix.getMatrix()[0].length);
    }

    @Test
    public void testParameterizedConstructor_ValidSize() {
        IntMatrix matrix = new IntMatrix(2, 4);
        assertEquals(2, matrix.getMatrix().length);
        assertEquals(4, matrix.getMatrix()[0].length);
    }

    @Test
    public void testArrayConstructor_ValidMatrix() {
        int[][] values = {{1, 0}, {0, 1}};
        IntMatrix matrix = new IntMatrix(values);
        assertEquals(1, matrix.getEntry(0, 0));
        assertEquals(1, matrix.getEntry(1, 1));
    }

    @Test
    public void testSetAndGetEntry() {
        IntMatrix matrix = new IntMatrix(2, 2);
        matrix.setEntry(0, 1, 1);
        assertEquals(1, matrix.getEntry(0, 1));
    }

    @Test
    public void testBoolSumByMatrix_Valid() {
        int[][] a = {{1, 0}, {0, 1}};
        int[][] b = {{0, 1}, {1, 0}};
        IntMatrix m1 = new IntMatrix(a);
        IntMatrix m2 = new IntMatrix(b);
        IntMatrix result = m1.boolSumByMatrix(m2);

        assertArrayEquals(new int[][]{{1, 1}, {1, 1}}, result.getMatrix());
    }

    @Test
    public void testBoolSumByMatrix_IncompatibleDimensions() {
        IntMatrix m1 = new IntMatrix(2, 2);
        IntMatrix m2 = new IntMatrix(3, 3);
        assertNull(m1.boolSumByMatrix(m2));
    }

    @Test
    public void testBoolMultiplyByMatrix_Valid() {
        int[][] a = {{1, 0}, {0, 1}};
        int[][] b = {{0, 1}, {1, 0}};
        IntMatrix m1 = new IntMatrix(a);
        IntMatrix m2 = new IntMatrix(b);
        IntMatrix result = m1.boolMultiplyByMatrix(m2);

        assertArrayEquals(new int[][]{{0, 1}, {1, 0}}, result.getMatrix());
    }

    @Test
    public void testBoolMultiplyByMatrix_IncompatibleDimensions() {
        IntMatrix m1 = new IntMatrix(2, 3);
        IntMatrix m2 = new IntMatrix(2, 2);
        assertNull(m1.boolMultiplyByMatrix(m2));
    }

    @Test
    public void testBoolSumAllMatrices() {
        IntMatrix[] matrices = {
                new IntMatrix(new int[][]{{1, 0}, {0, 0}}),
                new IntMatrix(new int[][]{{0, 1}, {0, 0}}),
                new IntMatrix(new int[][]{{0, 0}, {1, 0}})
        };

        IntMatrix result = IntMatrix.boolSumAllMatrices(matrices);
        assertArrayEquals(new int[][]{{1, 1}, {1, 0}}, result.getMatrix());
    }

    @Test
    public void testCalculateTransitiveClosure() {
        int[][] matrix = {
                {1, 1, 0},
                {0, 1, 1},
                {0, 0, 1}
        };
        IntMatrix m = new IntMatrix(matrix);
        IntMatrix closure = m.calculateTransitiveClosure();

        int[][] expected = {
                {1, 1, 1},
                {0, 1, 1},
                {0, 0, 1}
        };
        assertArrayEquals(expected, closure.getMatrix());
    }

    @Test
    public void testCalculateTransitiveClosure_NonSquare() {
        IntMatrix m = new IntMatrix(2, 3);
        assertNull(m.calculateTransitiveClosure());
    }
}
