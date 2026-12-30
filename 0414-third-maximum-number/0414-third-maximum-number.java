class Solution {
    public int thirdMax(int[] nums) {
        Long first = null;
        Long second = null;
        Long third = null;
        for (int n : nums) {
            long val = (long) n;
            
            if ((first != null && first == val) || 
                (second != null && second == val) || 
                (third != null && third == val)) {
                continue;
            }
            if (first == null || val > first) {
                third = second;
                second = first;
                first = val;
            } else if (second == null || val > second) {
                third = second;
                second = val;
            } else if (third == null || val > third) {
                third = val;
            }
        }
        return third == null ? first.intValue() : third.intValue();
    }
}