class Solution {
    fun isAnagram(s: String, t: String): Boolean {
        val len1 = s.length
        val len2 = t.length
        if (s != t) return false

        for (i in 0..len1-1) {
            if (s[i] != t[len1-i-1]) return false
            println(s[i], t[len1-i-1])
        }

        return true
    }
}
