import java.util.Scanner;

class HangmanGame {

	private static final String TERMINATION_STR = "exit";
	private String word;
	private char[] hidden;
	private int lettersToReveal;
	private int wrongLettersLeft = 7;
	private Scanner input = new Scanner(System.in);
	private StringBuffer wrongLetters = new StringBuffer();
	
	public HangmanGame() {
	}
	
	public void setWord(String w) {
		this.word = w;
	}
	
	public void play() {
		this.word = this.word.toUpperCase();
		setHidden();
		while(!finished()) {
			printHiddenWord();
			char l = readLetter();
			evaluateLetter(l);
		}
		printOutcome();
	}
	
	private void printOutcome() {
		System.out.println();
		if (isHiddenRevealed()) {
			printInfo("Congratulations! You found the word \""+word+"\"!");
		} else {
			printInfo("Such a pitty! The correct word was: \""+word+"\"!");
		}
	}
	
	private void printHiddenWord() {
		String hw = new String(hidden);
		System.out.println();
		System.out.println(hw);
	}
	
	private void setHidden() {
		hidden = new char[word.length()];
		for (int i = 0; i < hidden.length; i++) {
			char c = word.charAt(i);
			if (Character.isLetter(c) && (i>0) && (i<hidden.length-1)) {
				lettersToReveal++;
				hidden[i] = '*';
			} else {
				hidden[i] = c;
			}
		}
	}
	
	private boolean finished() {
		if (wrongLettersLeft < 0) return true;
		if (isHiddenRevealed()) return true;
		return false;
	}
	
	private char readLetter() {
		printInfo("Wrong letters so far: "+wrongLetters.toString());
		printInfo("Enter your next letter:");
		String userInput = input.nextLine();
		if (userInput.equals(TERMINATION_STR)) return 0;
		return userInput.charAt(0);
	}
	
	private void evaluateLetter(char l) {
		int oldLettersToReveal = lettersToReveal;
		l = Character.toUpperCase(l);
		for (int i = 0; i < hidden.length; i++) {
			if (l == word.charAt(i) && (hidden[i] == '*')) {
				hidden[i] = l;
				lettersToReveal--;
			} else if (l != word.charAt(i)) {
				continue;
			} else if (hidden[i] != '*') {
				printInfo("Letter \""+l+"\" is already revealed.");
				return;
			}
		}
		if (oldLettersToReveal == lettersToReveal) {
			wrongLetters.append('-').append(l);
			wrongLettersLeft--;
		}
	}
	
	private void printInfo(String msg) {
		System.out.println(msg);
	}
	
	private boolean isHiddenRevealed() {
		for (int i = 0; i < hidden.length; i++) {
			if (hidden[i] == '*') return false;
		}
		return true;
	}
}
