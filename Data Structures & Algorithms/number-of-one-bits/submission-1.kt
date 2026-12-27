class Solution {
    fun hammingWeight(n: Int): Int {
        // 2の何乗以下か調べる
        // 上で求めた値から引いていき、1のときだけカウントアップする

        var maxNum = 0
        for (i in 0..31) {
            if (2 ** i > n) {
                maxNum = i
            }
        }

        var newN = n
        var ans = 0
        for (i in i..0) {
            if (2 ** i < newN) {
                ans += 1
                newN -= 2 ** i
            }
        }

        return ans
    }
}
