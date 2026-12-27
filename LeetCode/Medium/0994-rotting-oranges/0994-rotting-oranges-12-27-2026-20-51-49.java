class Solution {
    static int[][] DIRECTIONS = {{1,0},{0,1},{-1,0},{0,-1}};
    public int orangesRotting(int[][] grid) {
        Queue<int[]> queue = new LinkedList<>();
        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[0].length; j++){
                if(grid[i][j] == 2) queue.offer(new int[]{i,j});
            }
        }

        int count = 0;
        while(!queue.isEmpty()){
            int size = queue.size();
            for(int k = 0; k < size; k++){
                int[] poll = queue.poll();
                int row = poll[0];
                int col = poll[1];
                for(int i = 0; i < 4; i++){
                    int nextRow = row + DIRECTIONS[i][0];
                    int nextCol = col + DIRECTIONS[i][1];
                    if(nextRow >= 0 && nextRow < grid.length && nextCol >= 0 && nextCol < grid[0].length
                    && grid[nextRow][nextCol] == 1) {
                        grid[nextRow][nextCol] = 2;
                        queue.offer(new int[]{nextRow, nextCol});
                    }
                }
            }
            if(!queue.isEmpty()) count++;
        }

        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[0].length; j++){
                if(grid[i][j] == 1) return -1;
            }
        }
        return count;
    }
}