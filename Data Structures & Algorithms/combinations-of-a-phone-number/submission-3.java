class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();

        if(digits == null || digits.length() == 0)
        {
            return result;
        }

        String[] mapping = {
            "", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"
        };

        backtrack(result, digits, mapping, 0, new StringBuilder());
        return result;
    }
    private void backtrack(List<String> result, String digits, String[] mapping, int index, StringBuilder current)
    {
        // Base case: we've processed all digits
        if(index == digits.length())
        {
            result.add(current.toString());
            return;
        }

        // Get the letters mapped to the current digit
        int digit = digits.charAt(index) - '0';
        String letters = mapping[digit];

        // Try each letter
        for(int i = 0; i < letters.length(); i++)
        {
            current.append(letters.charAt(i));
            backtrack(result, digits, mapping, index + 1, current);
            current.deleteCharAt(current.length() - 1); // backtrack
        }
    }
}
