public class BannerApp {

    // Static Inner Class
    static class CharacterPatternMap {
        char letter;
        String[] pattern;

        CharacterPatternMap(char letter, String[] pattern) {
            this.letter = letter;
            this.pattern = pattern;
        }
    }

    public static void main(String[] args) {

        CharacterPatternMap J = new CharacterPatternMap('J', new String[]{
                "  ***  ",
                "   *   ",
                "   *   ",
                "*  *   ",
                " **    "
        });

        CharacterPatternMap A = new CharacterPatternMap('A', new String[]{
                "  ***  ",
                " *   * ",
                " ***** ",
                " *   * ",
                " *   * "
        });

        CharacterPatternMap V = new CharacterPatternMap('V', new String[]{
                " *   * ",
                " *   * ",
                "  * *  ",
                "  * *  ",
                "   *   "
        });

        String word = "JAVA";

        // Print banner horizontally
        for (int row = 0; row < 5; row++) {
            StringBuilder line = new StringBuilder();

            for (char ch : word.toCharArray()) {
                if (ch == 'J') line.append(J.pattern[row]).append("  ");
                if (ch == 'A') line.append(A.pattern[row]).append("  ");
                if (ch == 'V') line.append(V.pattern[row]).append("  ");
            }

            System.out.println(line);
        }
    }
}