public class Main {

    static String word;
    static HangmanGame game;

    public static void main(String[] args) {
        setWord();    	
        game = new HangmanGame();
        game.setWord(word);
        game.play();
    }

    static void setWord() {
		WikiRandomWord w = null;
        try {
        	w = new WikiRandomWord();
        } catch(Exception ex) {
            // we could have done something here
        }
        word = (w == null) ? "" : w.toString();
    }
    
}
