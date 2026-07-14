import java.util.LinkedList;
import java.util.Queue;

class Pair{
    int row;
    int col;
    int ti;

    Pair(int row,int col, int ti){
        this.row = row;
        this.col = col;
        this.ti = ti;
    }
}
public class RottenOranges {
    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        int[][] vis = new int[n][m];
        Queue<Pair> q = new LinkedList<>();
        int fresh = 0;
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(grid[i][j] == 2){
                    vis[i][j] = 2;
                    q.add(new Pair(i,j,0));
                }else{
                    vis[i][j] = 0;
                }

                if(grid[i][j] == 1){
                    fresh++;
                }
            }
        }

        int[] drow = {-1,0,1,0};
        int[] dcol = {0,1,0,-1};
        int time = 0;
        int count = 0;
        while(!q.isEmpty()){
            Pair curr = q.poll();
            int r = curr.row;
            int c = curr.col;
            int t = curr.ti;
            time = Math.max(time,t);
            for(int i = 0; i < 4; i++){
                int nr = r + drow[i];
                int nc = c + dcol[i];

                if(nr >= 0 && nr < n && nc >= 0 && nc < m &&
                        grid[nr][nc] == 1 && vis[nr][nc] == 0){
                    q.add(new Pair(nr,nc,t+1));
                    vis[nr][nc] = 2;
                    count ++;
                }
            }
        }
        if(fresh != count) return -1;
        return time;
    }
}