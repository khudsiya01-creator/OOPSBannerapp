public class OOPS_UC4 {
     public static void main(String[] args) {
        // Precomputed banner lines (5 rows × 4 letters, space-separated)
        String[] bannerLines = {
            "  ***     ***   *****   ***** ",
            " *   *   *   *  *    *  *      ",
            " *   *   *   *  *****   ***** ",
            " *   *   *   *  *        *   * ",
            "  ***     ***   *****   ***** "
        };

        // Print all lines using a single loop
        for (String line : bannerLines) {
            System.out.println(line);
        }
    }

    private static void printRow(String[] letters) {
        StringBuilder line = new StringBuilder();
        for (int i = 0; i < letters.length; i++) {
            line.append(letters[i]);
            if (i < letters.length - 1) line.append(" ");
        }
        System.out.println(line.toString());
    }
}
