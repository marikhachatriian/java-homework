import java.util.Arrays;

public class ArrayTasks {

    /**
     * Prints all positive elements from the given integer array.
     */
    public static void printPositive(int[] n) {
        for (int x : n) {
            if (x > 0) {
                System.out.print(x + " ");
            }
        }
        System.out.println();
    }

    /**
     * Prints the elements of the given short array in reverse order.
     */
    public static void printReverse(short[] s) {
        for (int i = s.length - 1; i >= 0; i--) {
            System.out.print(s[i] + " ");
        }
        System.out.println();
    }

    /**
     * Finds and prints the largest element in the given long array.
     */
    public static void printMaxLong(long[] l) {
        long max = l[0];
        for (int i = 1; i < l.length; i++) {
            if (l[i] > max) {
                max = l[i];
            }
        }
        System.out.println(max);
    }

    /**
     * Finds and prints the smallest element in the given float array.
     */
    public static void printMinFloat(float[] f) {
        float min = f[0];
        for (int i = 1; i < f.length; i++) {
            if (f[i] < min) {
                min = f[i];
            }
        }
        System.out.println(min);
    }

    /**
     * Copies elements from array n into array m.
     */
    public static void copyArray(int[] n, int[] m) {
        for (int i = 0; i < n.length && i < m.length; i++) {
            m[i] = n[i];
        }
    }

    /**
     * Creates a new array containing the element-wise sum of two equal-length arrays.
     */
    public static int[] sumArrays(int[] array1, int[] array2) {
        int[] array3 = new int[array1.length];
        for (int i = 0; i < array1.length; i++) {
            array3[i] = array1[i] + array2[i];
        }
        return array3;
    }

    /**
     * Counts how many times a given number appears in the array.
     */
    public static int countOccurrences(int[] array, int k) {
        int count = 0;
        for (int x : array) {
            if (x == k) {
                count++;
            }
        }
        return count;
    }

    /**
     * Prints all unique combinations of three elements from the array.
     */
    public static void printTriples(int[] array) {
        for (int i = 0; i < array.length; i++) {
            for (int j = i + 1; j < array.length; j++) {
                for (int k = j + 1; k < array.length; k++) {
                    System.out.println("{" + array[i] + ", " + array[j] + ", " + array[k] + "}");
                }
            }
        }
    }

    /**
     * Sorts the array elements in descending order.
     */
    public static void sortDescending(int[] array) {
        for (int i = 0; i < array.length - 1; i++) {
            for (int j = i + 1; j < array.length; j++) {
                if (array[j] > array[i]) {
                    int temp = array[i];
                    array[i] = array[j];
                    array[j] = temp;
                }
            }
        }
    }

    /**
     * Returns a new array with even numbers first and odd numbers at the end.
     */
    public static int[] evensFirst(int[] array) {
        int[] result = new int[array.length];
        int index = 0;

        for (int x : array) {
            if (x % 2 == 0) {
                result[index++] = x;
            }
        }
        for (int x : array) {
            if (x % 2 != 0) {
                result[index++] = x;
            }
        }
        return result;
    }

    /**
     * Returns a new array with all zero elements removed.
     */
    public static double[] removeZeros(double[] array) {
        int count = 0;
        for (double x : array) {
            if (x != 0) {
                count++;
            }
        }

        double[] result = new double[count];
        int index = 0;
        for (double x : array) {
            if (x != 0) {
                result[index++] = x;
            }
        }
        return result;
    }

    /**
     * Prints the longest increasing subarray from the given array.
     */
    public static void printLongestIncreasingSubsequence(int[] array) {
        if (array.length == 0) return;

        int maxLen = 1, currentLen = 1;
        int bestStart = 0, currentStart = 0;

        for (int i = 1; i < array.length; i++) {
            if (array[i] >= array[i - 1]) {
                currentLen++;
                if (currentLen > maxLen) {
                    maxLen = currentLen;
                    bestStart = currentStart;
                }
            } else {
                currentLen = 1;
                currentStart = i;
            }
        }

        System.out.print("{");
        for (int i = bestStart; i < bestStart + maxLen; i++) {
            System.out.print(array[i]);
            if (i < bestStart + maxLen - 1) System.out.print(", ");
        }
        System.out.println("}");
    }

    /**
     * Converts a binary array of 0s and 1s into its decimal value.
     */
    public static int binaryToDecimal(int[] binary) {
        int decimal = 0;
        for (int bit : binary) {
            decimal = decimal * 2 + bit;
        }
        return decimal;
    }

    /**
     * Prints all elements above the main diagonal of a matrix.
     */
    public static void printAboveMainDiagonal(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = i + 1; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
        }
        System.out.println();
    }

    /**
     * Transposes a square matrix across its main diagonal in place.
     */
    public static void transposeMatrix(int[][] matrix) {
        int n = matrix.length;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
    }

    /**
     * Prints "YES" if every row has an even sum, or "NO" otherwise.
     */
    public static void checkRowsEvenSum(int[][] matrix) {
        for (int[] row : matrix) {
            int sum = 0;
            for (int val : row) {
                sum += val;
            }
            if (sum % 2 != 0) {
                System.out.println("NO");
                return;
            }
        }
        System.out.println("YES");
    }

    public static void main(String[] args) {
        // 1
        printPositive(new int[]{-3, 5, 0, 8, -1});

        // 2
        printReverse(new short[]{2, 5, 7});

        // 3
        printMaxLong(new long[]{10L, 450L, 23L, 999L});

        // 4
        printMinFloat(new float[]{3.5f, 1.2f, 8.4f, 0.9f});

        // 5
        int[] n = {1, 2, 3, 4};
        int[] m = new int[4];
        copyArray(n, m);
        System.out.println(Arrays.toString(m));

        // 6
        int[] a1 = {1, 5, 6, 4, 7};
        int[] a2 = {7, 4, 2, 3, 5};
        System.out.println(Arrays.toString(sumArrays(a1, a2)));

        // 7
        System.out.println(countOccurrences(new int[]{1, 5, 6, 4, 5}, 5));

        // 8
        printTriples(new int[]{1, 5, 6, 4});

        // 9
        int[] desc = {4, 1, 9, 2};
        sortDescending(desc);
        System.out.println(Arrays.toString(desc));

        // 10
        System.out.println(Arrays.toString(evensFirst(new int[]{1, 5, 6, 4, 9, 7, 1})));

        // 11
        System.out.println(Arrays.toString(removeZeros(new double[]{1, 0, 6, 4, 9, 0, 0})));

        // 12
        printLongestIncreasingSubsequence(new int[]{1, 5, 6, 4, 9, 0, 4, 7, 7, 9, 1});

        // 13
        System.out.println(binaryToDecimal(new int[]{1, 1, 0, 0, 1, 1}));

        // 14
        int[][] mat = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        printAboveMainDiagonal(mat);

        // 15
        transposeMatrix(mat);
        for (int[] row : mat) {
            System.out.println(Arrays.toString(row));
        }

        // 16
        int[][] evenMat = {
            {1, -1, 0, 0},
            {2, -2, 1, -1},
            {9, 7, 1, -17}
        };
        checkRowsEvenSum(evenMat);
    }
}
