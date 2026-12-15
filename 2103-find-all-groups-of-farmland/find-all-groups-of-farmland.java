class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length ;
        int n = land[0].length ;
        List<int[]> res = new ArrayList<>();
        for(int i = 0 ; i < m ; i++){
            for(int j = 0 ; j < n ; j++){
                if(land[i][j] == 1){
                    int r = i ;
                    int c = j ;
                    while(r < m-1 && land[r+1][c] == 1 ){
                        r++;
                    }
                    while(c < n-1 && land[r][c+1] == 1){
                        c++;
                    }
                    res.add(new int[]{i , j , r , c});
                    for(int x = i ; x <= r ; x++){
                        for(int y = j ; y <= c ; y++){
                            land[x][y] = 0 ;
                        }
                    }
                }
            }
        }
        return res.toArray(new int[res.size()][]);
    }
}