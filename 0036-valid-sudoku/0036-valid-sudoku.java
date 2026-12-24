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
            int r = row;
            int subloop = r + 3;
            for(int col =0; col < board[0].length; col += 3) {
                int c = col;
                int subloop2 = c + 3;
                Set <Character> sub = new HashSet<>();
                while (r < subloop) {
                    c = col;
                    while (c < subloop2) {
                        if (board[r][c] != '.' && !sub.add(board[r][c])) {
                        return false;
                        }
                        c ++;
                    }
                    r ++;
                }
                r = row;
                System.out.print(sub);
            }
        }
        return true;
    }
}