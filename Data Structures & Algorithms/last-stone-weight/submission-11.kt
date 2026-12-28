class Solution {
    fun lastStoneWeight(stones: IntArray): Int {
        // 1番大きい値と、2番目に大きい値を決める
        // 壊れたものを除きarrayを作り直す
        // 値が減ったものを反映する
        // arrayの最後に残った重量 もしくは 何も残らなかったら0を返す
        val st = stones.toMutableList()

        while (st.size > 1) {
            st.sortDescending()

            val first = st[0]
            val second = st[1]

            if (first > second) {
                st[0] -= st[1]
                st.removeAt(1)
            } else {
                st.removeFirst()
                st.removeFirst()
            }
        }

        if (st.size == 0) {
            return 0
        } else {
            return st[0]
        }
    }
}
