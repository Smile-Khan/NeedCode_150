class WordDictionary {

    private static class TrieNode {
        private final TrieNode[] children = new TrieNode[26];
        private boolean isEndOfWord;
    }

    private final TrieNode root;

    public WordDictionary() {
        this.root = new TrieNode();
    }

    public void addWord(String word) {
        TrieNode current = root;

        for(int index = 0; index < word.length(); index++)
        {
            int childrenIndex = word.charAt(index) - 'a';

            if(current.children[childrenIndex] == null)
            {
                current.children[childrenIndex] = new TrieNode();
            }
            current = current.children[childrenIndex];
        }
        current.isEndOfWord = true;
    }

    public boolean search(String word) {
        return searchFromNode(word, 0, root);
    }
    private boolean searchFromNode(String word, int index, TrieNode node)
    {
        if(node == null)
        {
            return false;
        }

        if(index == word.length())
        {
            return node.isEndOfWord;
        }

        char ch = word.charAt(index);
        if(ch == '.')
        {
            for(TrieNode child : node.children)
            {
                if(child != null && searchFromNode(word, index + 1, child))
                {
                    return true;
                }
            }
            return false;
        }
        int childIndex = ch - 'a';
        return searchFromNode(word, index + 1, node.children[childIndex]);
    }
}
