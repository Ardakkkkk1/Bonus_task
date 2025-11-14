public class KMP {

    // build prefix table for pattern
    public static int[] buildTable(String pattern) {
        int m = pattern.length();
        int[] table = new int[m];
        table[0] = 0;
        int j = 0;

        for (int i = 1; i < m; i++) {
            while (j > 0 && pattern.charAt(i) != pattern.charAt(j)) {
                j = table[j - 1];
            }
            if (pattern.charAt(i) == pattern.charAt(j)) {
                j++;
            }
            table[i] = j;
        }
        return table;
    }

    // search for pattern in text
    public static void search(String text, String pattern) {
        int n = text.length();
        int m = pattern.length();

        int[] table = buildTable(pattern);
        int j = 0;
        int count = 0;

        System.out.println("Searching for: \"" + pattern + "\"");
        System.out.println("In text: \"" + text + "\"");

        for (int i = 0; i < n; i++) {
            while (j > 0 && text.charAt(i) != pattern.charAt(j)) {
                j = table[j - 1];
            }
            if (text.charAt(i) == pattern.charAt(j)) {
                j++;
            }
            if (j == m) {
                System.out.println("Found at position: " + (i - m + 1));
                count++;
                j = table[j - 1];
            }
        }

        if (count == 0) {
            System.out.println("Pattern not found");
        } else {
            System.out.println("Total matches: " + count);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // test 1 - short string
        System.out.println("TEST 1 - Short String");
        String text1 = "mama_myla_ramu";
        String pattern1 = "ma";
        search(text1, pattern1);

        // test 2 - medium string
        System.out.println("TEST 2 - Medium String");
        String text2 = "abracadabrabrabracadabra";
        String pattern2 = "abra";
        search(text2, pattern2);

        // test 3 - longer string
        System.out.println("TEST 3 - Longer String");
        String text3 = "inthisprojectweimplementastringsearchalgorithmtofindpatternsinslightlylongertextswherepatternsmayrepeatmultipletimes";
        String pattern3 = "pattern";
        search(text3, pattern3);

        // extra test - no match
        System.out.println("TEST 4 - No Match");
        search("hello world", "xyz");
    }
}