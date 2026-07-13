import java.io.InputStream;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.regex.Pattern;
import java.io.DataInputStream;

class WikiRandomWord {

	public static final String WIKI_URL_STR = "http://toolserver.org/~hippietrail/randompage.fcgi?langname=English";
	private static final int TAGS_TO_SKIP = 4;
	private URL url;
	private String word;
	
	public WikiRandomWord() throws MalformedURLException, IOException{
		url = new URL(WIKI_URL_STR);
		extractWord();
	}
	
	private void extractWord() throws MalformedURLException, IOException {
		InputStream is = url.openStream();
		DataInputStream input = new DataInputStream(is);
	/*
		DataInputStream input = new DataInputStream(
			new java.io.FileInputStream(
				new java.io.File("temp.tmp")));
	*/
		StringBuffer buffer = new StringBuffer();
		for (int skippedTags = 0; skippedTags < TAGS_TO_SKIP; skippedTags++) {
			for (char c = (char)input.readByte(); c != '>'; c = (char)input.readByte());
		}
		for (char c = (char)input.readByte(); c != '-'; c = (char)input.readByte()) {
			buffer.append(c);
		}
		buffer.deleteCharAt(buffer.length()-1); // remove trailing space
		this.word = buffer.toString();
		input.close();
	}
	
	public String toString() {
		return this.word;
	}
}
