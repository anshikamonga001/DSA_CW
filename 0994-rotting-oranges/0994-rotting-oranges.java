class Solution {
    public int orangesRotting(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        Queue<int[]> q = new LinkedList<>();
        int fresh = 0;
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                if(grid[i][j]==2) q.add(new int[]{i,j,0});
                else if(grid[i][j]==1) fresh++;
            }
        }
        if(fresh==0) return 0;
        int time = 0;
        int[][] dir = {{-1,0},{1,0},{0,-1},{0,1}};
        while(!q.isEmpty()){
            int[] curr = q.poll();
            int r = curr[0];
            int c = curr[1];
            int t = curr[2];
            time = Math.max(t,time);
            for(int i=0;i<4;i++){
                int nr = r + dir[i][0];
                int nc = c + dir[i][1];
                if(nr>=0 && nr<rows && nc>=0 && nc<cols && grid[nr][nc]==1){
                    grid[nr][nc] = 2;
                    fresh--;
                    q.add(new int[]{nr,nc,t+1});
                }
            }
        }
        if(fresh==0) return time;
        else return -1;
    }
}