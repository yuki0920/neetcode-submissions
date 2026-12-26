class Solution {
    fun hasDuplicate(nums: IntArray): Boolean {
        val sorted_nums = nums.sortedArray()
        val last = sorted_nums.size - 2
        if (last == -1) return false

        var prev = ""
        for (i in last) {
            if (sorted_nums[i] == sorted_nums[i+1]) return true
        }

        return false
    }
}
