class Solution {
    fun hasDuplicate(nums: IntArray): Boolean {
        val sorted_nums = nums.sortedArray()

        for (i in 0..sorted_nums.size-2) {
            if (sorted_nums[i] == sorted_nums[i+1]) return true
        }

        return false
    }
}
