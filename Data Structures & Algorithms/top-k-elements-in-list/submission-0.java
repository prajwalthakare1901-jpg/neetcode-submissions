class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freqMap=new HashMap<>();
        // finding frequency of each element
        for(int i: nums){
            freqMap.put(i, freqMap.getOrDefault(i,0)+1);
        }

        List<int[]> arr = new ArrayList<>();
        //converting to list of arr[] 
        for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
            arr.add(new int[] {entry.getValue(), entry.getKey()});
        }
        //sorting based on highest first
        arr.sort((a, b) -> b[0] - a[0]);

        int[] res = new int[k];
        // top k
        for (int i = 0; i < k; i++) {
            res[i] = arr.get(i)[1];
        }
        
        return res;
    }
}
