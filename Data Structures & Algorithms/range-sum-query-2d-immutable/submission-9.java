class NumMatrix {

    private int[][] sumMatrix;

    public NumMatrix(int[][] matrix) {
        sumMatrix = new int[matrix.length][matrix[0].length];

        for (int row = 0; row < matrix.length; row++) {
            for (int column = 0; column < matrix[0].length; column++) {
                if (row - 1 >= 0 && column - 1 >= 0)
                    sumMatrix[row][column] -= sumMatrix[row - 1][column - 1];
                if (row - 1 >= 0)
                    sumMatrix[row][column] += sumMatrix[row - 1][column];
                if (column - 1 >= 0)
                    sumMatrix[row][column] += sumMatrix[row][column - 1];

                sumMatrix[row][column] += matrix[row][column];
            }
        }
    }
    
    public int sumRegion(int row1, int col1, int row2, int col2) {
        int sum = sumMatrix[row2][col2];
        if (row1 - 1 >= 0 && col1 - 1 >= 0)
            sum += sumMatrix[row1 - 1][col1 - 1];
        if (row1 - 1 >= 0)
            sum -= sumMatrix[row1 - 1][col2];
        if (col1 - 1 >= 0)
            sum -= sumMatrix[row2][col1 - 1];

        return sum;
    }
}

/**
 * Your NumMatrix object will be instantiated and called as such:
 * NumMatrix obj = new NumMatrix(matrix);
 * int param_1 = obj.sumRegion(row1,col1,row2,col2);
 */