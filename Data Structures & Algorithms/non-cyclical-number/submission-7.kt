class Solution {
    fun isHappy(n: Int): Boolean {
        // 見つけた数字を入れる
        val seen = mutableSetOf<Int>()
        var current = n
        while(true) {
            val nums = current.toString().toCharArray()
            var ans = 0
            for (x in nums) {
                val digit = x.digitToInt()
                ans += digit * digit
            }
            if (ans == 1) return true
            if (ans in seen) return false

            seen.add(ans)
            current = ans
        }
    }
}
