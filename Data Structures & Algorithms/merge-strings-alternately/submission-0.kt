class Solution {
    fun mergeAlternately(word1: String, word2: String): String {
        // 2つの文字列をループで走査する
        // どちらかのインデックスが最後になったら、もう一方の残りを足す
        val len1 = word1.indices()
        val len2 = word2, indices()
        last = min(len1, len2)
        val ans = ""
        for (i in 0..last) {
            if (len1 >= i) { ans.append(word[i]) }
            if (len2 >= i) { ans.append(word[i]) }
        }

        return ans
    }
}
