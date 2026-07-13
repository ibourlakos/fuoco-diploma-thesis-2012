import java.util.Random;

public class EasyRandomWord {

    private static final Random RNG = new Random();

    public static final String[] WORDS = new String[] {
        "apple",
        "fruit",
        "house",
        "ball",
        "ice-cream",
        "candy"
    };

    public static String getOne() {
        return WORDS[RNG.nextInt(WORDS.length)];
    }
}
