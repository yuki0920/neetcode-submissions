class Solution {
    fun mergeAlternately(word1: String, word2: String): String {
        // 2つの文字列をループで走査する
        // どちらかのインデックスが最後になったら、もう一方の残りを足す
        val len1 = word1.length
        val len2 = word2.length
        val last = maxOf(len1, len2)
        val ans = StringBuilder()
        for (i in 0..last) {
            if (len1 >= i) { ans.append(word1[i]) }
            if (len2 >= i) { ans.append(word2[i]) }
        }

        return ans.toString()
    }
}
