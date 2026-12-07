class Solution {
    public boolean isValidSudoku(char[][] board) {
        boolean[][] rows = new boolean[9][9];
        boolean[][] columns = new boolean[9][9];
        boolean[][] boxes = new boolean[9][9];

        int boxIndex = 0;
        for (int row = 0; row < 9; row++) {
            for (int column = 0; column < 9; column++) {
                if (Character.isDigit(board[row][column])) {
                    // Check rows
                    if (rows[row][board[row][column] - '1'])
                        return false;
                    else
                        rows[row][board[row][column] - '1'] = true;

                    // Check Columns
                    if (columns[column][board[row][column] - '1'])
                        return false;
                    else
                        columns[column][board[row][column] - '1'] = true;

                    // Check box
                    boxIndex = (row / 3 * 3) + column / 3;
                    if (boxes[boxIndex][board[row][column] - '1'])
                        return false;
                    else
                        boxes[boxIndex][board[row][column] - '1'] = true;
                }
            }
        }

        return true;
    }
}
