import java.util.Properties;

public class ExplicitContextProperties extends Properties {

	private static ExplicitContextProperties instance = null;
	
	public ExplicitContextProperties() {
		setProperty("user.age","8");
		setProperty("network.connected","false");
	}
	
	public static ExplicitContextProperties getInstance() {
		if (instance == null) instance = new ExplicitContextProperties();
		return instance;
	}
	
}
