import java.util.*;

// Pair class to store a word and its level (steps)
class Pair {
    String st;
    int num;

    Pair(String s, int n) {
        this.st = s;
        this.num = n;
    }
}

public class WordLadder {

    // BFS Solution
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(beginWord, 1));

        Set<String> st = new HashSet<>(wordList);

        // Remove beginWord to avoid revisiting
        st.remove(beginWord);

        while (!q.isEmpty()) {
            String word = q.peek().st;
            int steps = q.peek().num;
            q.remove();

            if (word.equals(endWord))
                return steps;

            for (int i = 0; i < word.length(); i++) {

                for (char ch = 'a'; ch <= 'z'; ch++) {
                    char[] replacedArray = word.toCharArray();
                    replacedArray[i] = ch;
                    String replacedWord = new String(replacedArray);

                    if (st.contains(replacedWord)) {
                        st.remove(replacedWord);
                        q.add(new Pair(replacedWord, steps + 1));
                    }
                }
            }
        }

        return 0;
    }

    // ------- DRIVER CODE -------
    public static void main(String[] args) {
        WordLadder sol = new WordLadder();

        String beginWord = "hit";
        String endWord = "cog";

        List<String> wordList = Arrays.asList(
                "hot", "dot", "dog", "lot", "log", "cog"
        );

        int result = sol.ladderLength(beginWord, endWord, wordList);

        System.out.println("Shortest transformation sequence length: " + result);
    }
}
