public class BannerOOPS2 {
    public static void main(String[] args) {
        // Each letter is 7 lines tall and 9 characters wide
        // Construct line by line using String.join(" ", ...)

        // Line 1
        System.out.println(String.join(" ",
            "  *****  ", "  *****  ", "  *****  ", "  *****  "));
        
        // Line 2
        System.out.println(String.join(" ",
            " *     * ", " *     * ", " *     * ", " *       "));
        
        // Line 3
        System.out.println(String.join(" ",
            " *     * ", " *     * ", " *     * ", " *       "));
        
        // Line 4
        System.out.println(String.join(" ",
            " *     * ", " *     * ", "  *****  ", "  *****  "));
        
        // Line 5
        System.out.println(String.join(" ",
            " *     * ", " *     * ", " *       ", "       * "));
        
        // Line 6
        System.out.println(String.join(" ",
            " *     * ", " *     * ", " *       ", " *     * "));
        
        // Line 7
        System.out.println(String.join(" ",
            "  *****  ", "  *****  ", " *       ", "  *****  "));
    }
}