class Solution {
    fun isAnagram(s: String, t: String): Boolean {
        val len1 = s.length
        val len2 = t.length
        if (s != t) return false

        val sortedS = s.s.toCharArray().sorted()
        val sortedT = t.s.toCharArray().sorted()

        for (i in 0..len1-1) {
            if (sortedS[i] != sortedT[i]) return false
        }

        return true
    }
}
