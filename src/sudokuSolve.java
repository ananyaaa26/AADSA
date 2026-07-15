public class sudokuSolve {
    public void solveSudoku(char[][] grid){
        solve(0,0,grid);
    }
    public boolean solve(int r,int c, char[][] grid){

        if(r == 9) return true;
        if(c == 9) return solve(r+1,0,grid);
        if(grid[r][c] != '.') return solve(r+1,c,grid);
        for(char ch = '1'; ch <= '9'; ch++){
            if(isValid(ch,r,c,grid)){
                grid[r][c] = ch;
                if(solve(r+1,c,grid)) return true;
                grid[r][c] = '.';
            }
        }
        return true;
    }
    public boolean isValid(char ch, int r, int c, char[][] grid){
        for(int i = 0; i < 9; i++){
            if(grid[i][c] == ch)return false;
        }
        for(int i = 0; i < 9; i++){
            if(grid[r][i] == ch)return false;
        }
        int sRow = (r/3)*3;
        int sCol = (c/3)*3;

        for(int i = sRow; i < sRow+3; i++){
            for (int j = sCol; j < sCol+3; j++) {
                if(grid[i][j] == ch) return false;
            }
        }
        return true;
    }
}
