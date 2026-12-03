package jlti.io.keyboardOutput;

/**
 * The class ansi code the keyboard
 */
public class keyboardCode {
    public final static int[] BACKSPACE = {127, 0, 0, 0, 0};
    public final static int[] TAB       = {9, 0, 0, 0, 0};
    public final static int[] ENTER     = {13, 0, 0, 0, 0};
    public final static int[] SPACE     = {32, 0, 0, 0, 0};
    public final static int[] ESC       = {27, 0, 0, 0, 0};

    public final static int[] UP        = {27, 91, 65, 0, 0};
    public final static int[] DOWN      = {27, 91, 66, 0, 0};
    public final static int[] RIGHT     = {27, 91, 67, 0, 0};
    public final static int[] LEFT      = {27, 91, 68, 0, 0};

    public static int[] HOME;
    public static int[] END;

    static {
        String os = System.getProperty("os.name").toLowerCase();

        if (os.contains("win")) {
            HOME = new int[] {27, 91, 49, 126, 0};
            END  = new int[] {27, 91, 52, 126, 0};
        } else {
            HOME = new int[] {27, 91, 72, 0, 0};
            END  = new int[] {27, 91, 70, 0, 0};
        }
    }

    public final static int[] INSERT    = {27, 91, 50, 126, 0};
    public final static int[] DELETE    = {27, 91, 51, 126, 0};
    public final static int[] PAGE_UP   = {27, 91, 53, 126, 0};
    public final static int[] PAGE_DOWN = {27, 91, 54, 126, 0};

    public final static int[] F1        = {27, 79, 80, 0, 0};
    public final static int[] F2        = {27, 79, 81, 0, 0};
    public final static int[] F3        = {27, 79, 82, 0, 0};
    public final static int[] F4        = {27, 79, 83, 0, 0};
    public final static int[] F5        = {27, 91, 49, 53, 126};
    public final static int[] F6        = {27, 91, 49, 55, 126};
    public final static int[] F7        = {27, 91, 49, 56, 126};
    public final static int[] F8        = {27, 91, 49, 57, 126};
    public final static int[] F9        = {27, 91, 50, 48, 126};
    public final static int[] F10       = {27, 91, 50, 49, 126};
    public final static int[] F11       = {27, 91, 50, 51, 126};
    public final static int[] F12       = {27, 91, 50, 52, 126};

    /**
     * The function mixChar
     * <p>mixChar(setChar('F'), ...)</p>
     * @param arrays
     * @return list the key
     */
    public static int[] mixChar(int[]... arrays) {
        int size = 0;
        for (int[] array : arrays) {
            for (int val : array) {
                if (val != 0) size++;
            }
        }
        int[] out = new int[size];
        int outi = 0;
        for (int[] array : arrays) {
            for (int val : array) {
                if (val != 0) {
                    out[outi++] = val;
                }
            }
        }
        return out;
    }

    /**
     * the function for set char in list the key
     * <p>setChar('F')</p>
     * @param i
     * @return
     */
    public static int[] setChar(char i) {
        return new int[] {(int)i, 0, 0, 0, 0};
    }

    /**
     * the function is operator key buttons
     * <p>equals(key, setChar('F'))</p>
     * <p>equals(key, mixChar(TAB, setChar('F')))</p>
     * @param ic
     * @param code
     * @return true/false
     */
    public static boolean equals(int[] ic, int[] code) {
        int lenIc = 0;
        while (lenIc < ic.length && ic[lenIc] != 0) lenIc++;

        int lenCode = 0;
        while (lenCode < code.length && code[lenCode] != 0) lenCode++;

        if (lenIc != lenCode || lenIc == 0) {
            return false;
        }

        if (lenIc == 2 && (ic[0] == TAB[0] || ic[1] == TAB[0])) {
            return (ic[0] == code[0] && ic[1] == code[1])
                    || (ic[0] == code[1] && ic[1] == code[0]);
        }

        for (int i = 0; i < lenIc; i++) {
            if (ic[i] != code[i]) {
                return false;
            }
        }
        return true;
    }
}