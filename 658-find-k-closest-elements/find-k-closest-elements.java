class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        List<int[]> list = new ArrayList<>();
        List<Integer> res = new ArrayList<>();
        for(int num : arr){
            int[] diff = new int[2];
            diff[0] = Math.abs(num - x);
            diff[1] = num ;
            list.add(diff);
        }
        list.sort(Comparator.comparingInt(row -> row[0]));
        for(int i = 0 ;  i< k ; i++){
            int[] nums = list.get(i);
            res.add(nums[1]);
        }
        res.sort(Comparator.naturalOrder());
        return res ;
    }
}