class Solution {
    fun hammingWeight(n: Int): Int {
        // 2の何乗以下か調べる
        // 上で求めた値から引いていき、1のときだけ数え上げる

        var maxNum = 0
        for (i in 0..31) {
            val power = 1 shl i
            if (poweri > n) {
                maxNum = i
            }
        }

        var newN = n
        var ans = 0
        for (i in maxNum downTo 0) {
            val power = 1 shl i
            if (power <= newN) {
                ans += 1
                newN -= power
            }
        }

        return ans
    }
}
