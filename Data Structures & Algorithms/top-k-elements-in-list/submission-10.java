class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int n = nums.length;

        Map<Integer, Integer> map = new HashMap<>();

        for(int val:nums){
            map.put(val, map.getOrDefault(val,0)+1);
        }

        List<int[]> list = new ArrayList<>();

        for(Map.Entry<Integer,Integer> pair : map.entrySet()){
            list.add(new int[]{pair.getValue(), pair.getKey()});
        }

        list.sort( (a,b) -> b[0] - a[0] );

        int[] res = new int[k];

        for(int j=0;j<k;j++){
            res[j] = list.get(j)[1];
        }

        return res;
    }
}
