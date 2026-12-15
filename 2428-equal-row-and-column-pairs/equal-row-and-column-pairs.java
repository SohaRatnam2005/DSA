class Solution {
    public int equalPairs(int[][] grid) {
        int n = grid.length ;
        Map<List<Integer> , Integer> map = new HashMap<>();
        for(int r = 0 ; r < n ; r++){
            List<Integer> row = new ArrayList<>(n);
            for (int c = 0; c < n; c++) {
                row.add(grid[r][c]);
            }
            map.put(row , map.getOrDefault(row , 0 )+1);
        }
        int count = 0;

        for (int c = 0; c < n; c++) {
            List<Integer> col = new ArrayList<>(n);
            for (int r = 0; r < n; r++) {
                col.add(grid[r][c]);
            }
            count += map.getOrDefault(col, 0);
        }
        return count ;
    }
}