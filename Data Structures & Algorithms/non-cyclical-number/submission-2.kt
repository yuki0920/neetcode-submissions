class Solution {
    fun isHappy(n: Int): Boolean {
        // 見つけた数字を入れる
        val seen = intArrayOf()
        for {
            var nums = n.toString().toCharArray()
            val ans = 0
            for (x in nums) {
                ans += x ** 2
            }
            if (ans == 1) return true
            if (ans in seen) return false

            seen.append(ans)
        }
    }
}
