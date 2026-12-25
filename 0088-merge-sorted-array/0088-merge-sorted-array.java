class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = m - 1;          // nums1 ke valid elements ka last pointer
        int j = n - 1;          // nums2 ka last pointer
        int k = m + n - 1;      // nums1 ke total size ka last pointer

        // Dono arrays ko peeche se compare karke bada element last mein rakho
        while (i >= 0 && j >= 0) {
            if (nums1[i] > nums2[j]) {
                nums1[k] = nums1[i];
                i--;
            } else {
                nums1[k] = nums2[j];
                j--;
            }
            k--;
        }

        // Agar nums2 mein koi chote elements bach gaye hon, toh unhe copy karo
        while (j >= 0) {
            nums1[k] = nums2[j];
            j--;
            k--;
        }
    }
}
