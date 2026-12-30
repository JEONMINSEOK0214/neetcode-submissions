class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();   // 숫자 → 위치

        for (int i = 0; i < nums.length; i++) {
            int diff = target - nums[i];                // 1. 필요한 짝을 구한다
            if (seen.containsKey(diff)) {               // 2. 앞에서 본 적 있으면
                return new int[]{seen.get(diff), i};    //    두 위치를 반환하고 끝
            }
            seen.put(nums[i], i);                       // 3. 없으면 지금 숫자를 적어 둔다
        }

        return new int[0];                              // 짝이 없을 때
    }
}
