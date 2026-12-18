class Solution {
    public int[] twoSum(int[] numbers, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int k = 0; k < numbers.length; k++) {
            map.put(numbers[k], k);
        }
        int diff = 0;
        int j = 0;
        int i = 0;
        while (i < numbers.length) {
            diff = target - numbers[i];
            if (map.containsKey(diff) && map.get(diff) != i) { 
                j = map.get(diff);
                break;
            }
            i++;
        }
        return new int[]{i+1, j+1};
    }
}
