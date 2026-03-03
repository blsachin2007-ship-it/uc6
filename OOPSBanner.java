public class OOPSBanner {
    private static String[] getOPattern() {
        return String.join("\n", "  *****  ", " *     * ", "*       *","*       *","*       *"," *     * ", "  *****  " ).split("\n");
    }
    private static String[] getPPattern() {
        return String.join("\n", "*******  ", "*       * ", "*       *","*******  ", "*        ", "*        ", "*        " ).split("\n");
    }
    private static String[] getSPattern() {
        return String.join("\n", " ******* ", "*        ", "*        ", " ******* ", "        *", "        *", " ******* " ).split("\n");
    }
    public static void main(String[] args) {
        String[][] banner = { getOPattern(), getOPattern(), getPPattern(), getSPattern() };
        for (int line = 0; line < 7; line++) {
            for (String[] letterPattern : banner) {
                System.out.print(letterPattern[line]);
            }
            System.out.println();
        }
    }
}