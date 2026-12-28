class Solution {
    fun singleNumber(nums: IntArray): Int {
        // ソートする
        nums.sort()

        // 2stepごと走査していく
        for (i in 0 until nums.size - 1 step 2) { 
            if (nums[i] != nums[i + 1]) return nums[i]
        }

        // 最初の値と次の値が異なったら最初の値が1つのもの
        return nums.last()
    }
}
