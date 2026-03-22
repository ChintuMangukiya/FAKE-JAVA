public class validSudoku {
    public static void main(String[] args) {

        char arr[][] = new char[][]{{'5','3','.','.','7','.','.','.','.'}
,{'6','.','.','1','9','5','.','.','.'}
,{'.','9','8','.','.','.','.','6','.'}
,{'8','.','.','.','6','.','.','.','3'}
,{'4','.','.','8','.','3','.','.','1'}
,{'7','.','.','.','2','.','.','.','6'}
,{'.','6','.','.','.','.','2','8','.'}
,{'.','.','.','4','1','9','.','.','5'}
,{'.','.','.','.','8','.','.','7','9'}};

        System.out.println(isValidSudoku(arr));
    }

    public static boolean isValidSudoku(char[][] board) {
        return isValidSudoku(board, 0, 0);
    }

    public static boolean isValidSudoku(char[][] board, int row, int column) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (!isValid(board, i, j)) {
                    return false;
                }
            }
        }
        return true;
//        if (column == 8) {
//            return isValid(board, row, column) && isValidSudoku(board, row + 1, column - 1);
//        } else if (row == 8) {
//            return isValid(board, row, column);
//        } else {
//            return isValid(board, row, column) && isValidSudoku(board, row + 1, column + 1);
//        }
        // return false;
    }

    static boolean isValid(char[][] board, int row, int column) {
        if (board[row][column] == '.') {
            return true;
        }
        for (int i = 0; i < 9; i++) {
            if (i != row && board[i][column] == board[row][column]) {
                return false;
            }
            if (i != column && board[row][i] == board[row][column]) {
                return false;
            }
        }
        int modRow = (row / 3) + 1;
        int modColumn = (column / 3) + 1;
        for (int i = ((modRow) * 3) - 1; i >= (((modRow) * 3) - 3); i--) {
            for (int j = ((modColumn) * 3) - 1; j >= (((modColumn) * 3) - 3); j--) {
                if (!(i == row && j == column) && board[i][j] == board[row][column]) {
                    return false;
                }
            }
        }
        return true;
    }
}
