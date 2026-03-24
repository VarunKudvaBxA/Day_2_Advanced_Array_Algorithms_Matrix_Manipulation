public class Minesweeper {
    public static char[][] updateBoard(char[][] board) {
        int m = board.length, n = board[0].length;
        int[] dx = {-1,-1,-1,0,0,1,1,1};
        int[] dy = {-1,0,1,-1,1,-1,0,1};
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] == 'E') {
                    int count = 0;
                    for (int d = 0; d < 8; d++) {
                        int ni = i + dx[d];
                        int nj = j + dy[d];
                        if (ni >= 0 && nj >= 0 && ni < m && nj < n
                                && board[ni][nj] == 'M') {
                            count++;
                        }
                    }
                    board[i][j] = count == 0 ? '0' : (char)(count + '0');
                }
            }
        }
        return board;
    }
    public static void main(String[] args) {
        char[][] board = {
                {'E','E','E'},
                {'E','M','E'},
                {'E','E','E'}
        };
        updateBoard(board);
        for (char[] row : board) {
            for (char c : row)
                System.out.print(c + " ");
            System.out.println();
        }
    }
}