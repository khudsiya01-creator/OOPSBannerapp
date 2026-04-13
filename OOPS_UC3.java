public class OOPS_UC3 {
   public static void main(String[] args) {
        // Each letter is 5 rows tall; we'll print row by row
        String[] row0 = {"  ***  ", "  ***  ", "***** ", "***** "}; // O O P S top row
        String[] row1 = {" *   * ", " *   * ", "*    * ", "*     "};
        String[] row2 = {" *   * ", " *   * ", "***** ", "***** "};
        String[] row3 = {" *   * ", " *   * ", "*     ", "     * "};
        String[] row4 = {"  ***  ", "  ***  ", "***** ", "***** "};

        // Print each row, concatenating letters with 1 space between
        printRow(row0);
        printRow(row1);
        printRow(row2);
        printRow(row3);
        printRow(row4);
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
 
