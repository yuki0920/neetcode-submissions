class Solution {
    fun hasDuplicate(nums: IntArray): Boolean {
        val sorted_nums = nums.sort()
        last = nums.length() - 2
        if (last = -1) return false

        var prev = ""
        for (i in last) {
            if (nums[i] == nums[i+1]) return true
        }

        return false
    }
}
