import gr.uop.cst.context.base.ContextSource;

public class NetworkAvailabilitySource extends ContextSource<Boolean> {
    
	private ExplicitContextProperties props;
	
    public NetworkAvailabilitySource() {
	    props = ExplicitContextProperties.getInstance();
    }

	public Boolean getValue() {
		return Boolean.parseBoolean(props.getProperty("network.connected"));
	}
	
	public float getConfidence() {
		return 1.0f;
	}
	
	public int getMinimumRefreshPeriod() {
		return 1000;
	}
	
	public boolean isAvailable() {
		return true;	
	}
}
