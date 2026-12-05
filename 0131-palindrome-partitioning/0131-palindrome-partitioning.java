class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> ans = new ArrayList<>();
        List<String> ds = new ArrayList<>();
        func(ans, ds, 0, s);
        return ans;
    }

    public static void func(List<List<String>> ans, List<String> ds, int index, String s) {
        if (index == s.length()) {
            ans.add(new ArrayList<>(ds));
            return;
        }

        for (int i = index; i < s.length(); i++) {
            if (isPalin(s, index, i)) {
                ds.add(s.substring(index, i + 1));//kyuki last wala exclude hota hai to isliy3 i+1 jisse i tak include ho jaye
                func(ans, ds, i + 1, s);
                ds.removeLast();
            }
        }
    }

    public static boolean isPalin(String s, int start, int end) {
        while (start <= end) {
            if (s.charAt(start) != s.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
}