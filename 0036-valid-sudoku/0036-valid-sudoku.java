class Solution {
    public boolean isValidSudoku(char[][] board) {
      //Check for occuring of element in row and column
      for(int i=0;i<board.length;i++){
        for(int j=0;j<board[0].length;j++){
            char curr = board[i][j];
        if (curr == '.') continue; 
        for (int k = j + 1; k < board[0].length; k++) {
            if (board[i][k] == curr) {
                return false;
            }
        }
        for (int k = i + 1; k < board.length; k++) {
            if (board[k][j] == curr) {
                return false;
            }
        }
        }
      }

   // Check for occurring of element in all nine 3x3 submatrices
        for (int row1 = 0; row1 < 9; row1 += 3) {
            for (int col1 = 0; col1 < 9; col1 += 3) {
                int row2 = row1 + 2;
                int col2 = col1 + 2;
                HashMap<Integer, Integer> map = new HashMap<>();
                for (int i = row1; i <= row2; i++) {
                    for (int j = col1; j <= col2; j++) {
                        if (board[i][j] == '.') continue; // check BEFORE subtracting '0'
                        int num = board[i][j] - '0';
                        map.put(num, map.getOrDefault(num, 0) + 1);
                    }
                }
                for (int key : map.keySet()) {
                    if (map.get(key) != 1) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}