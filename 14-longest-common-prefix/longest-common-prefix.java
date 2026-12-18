class Solution {
    public String longestCommonPrefix(String[] str) {
        Arrays.sort(str);
        StringBuilder ans = new StringBuilder("");
        if(str.length == 1)
            return str[0];

        String first = str[0];
        String last = str[str.length - 1];

        for(int index = 0; index < Math.min(first.length(), last.length()); index++){
            if(first.charAt(index) != last.charAt(index))
                return ans.toString();

            ans.append(first.charAt(index));
        }

        return ans.toString();
    }
}