// https://leetcode.com/problems/find-common-elements-between-two-arrays/

// 7ms - Production Ready 
class Solution {
    public int[] findIntersectionValues(int[] nums1, int[] nums2) {
        int c1 = 0, n1 = nums1.length;
        int c2 = 0, n2 = nums2.length;

        Set<Integer> s1 = new HashSet<>();
        Set<Integer> s2 = new HashSet<>();

        int i1 = 0, i2 = 0;
        for (int num: nums2) s2.add(num);

        for (int num : nums1) {
            if (s2.contains(num)) { c1++; s1.add(num); }
        }

        for (int num : nums2) {
            if (s1.contains(num)) c2++;
        }

        return new int[]{c1,c2};

    }
}
