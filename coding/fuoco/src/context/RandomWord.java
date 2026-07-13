import java.util.Random;

public class RandomWord {

    private static final Random RNG = new Random();

    public static final String[] WORDS = new String[] {
        "warfare",
        "peace",
        "crime",
        "punishment",
        "light",
        "darkness"
    };

    public static String getOne() {
        return WORDS[RNG.nextInt(WORDS.length)];
    }
}
