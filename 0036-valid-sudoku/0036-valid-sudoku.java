class Solution {
    public boolean isValidSudoku(char[][] board) {
        for (int row = 0; row < board.length; row ++) {
            Set <Character> vrow = new HashSet<>();
            for (int col = 0; col < board[0].length; col ++) {
                if (board[row][col] != '.' && !vrow.add(board[row][col])) {
                    return false;
                }
            }
        }

        for (int col = 0; col < board[0].length; col ++) {
            Set <Character> vcol = new HashSet<>();
            for (int row = 0; row < board.length; row ++) {
                if (board[row][col] != '.' && !vcol.add(board[row][col])) {
                    return false;
                }
            }
        }

        for(int row =0; row < board.length; row += 3) {
            for(int col =0; col < board[0].length; col += 3) {

                Set <Character> sub = new HashSet<>();
                for (int r = row; r < row + 3; r ++) {
                    for (int c = col; c < col + 3; c ++) {
                        System.out.print("visiting" + r +"," + c);
                        if (board[r][c] != '.' && !sub.add(board[r][c])) {
                        return false;
                        }
             
                    }

                }

            }
        }
        return true;
    }
}