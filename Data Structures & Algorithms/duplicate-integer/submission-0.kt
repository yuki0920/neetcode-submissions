class Solution {
    fun hasDuplicate(nums: IntArray): Boolean {
        var ans = false
        for (i in nums) {
            if nums.contains(i) {
                ans = true
                return
            }
        }

        return ans
    }
}
