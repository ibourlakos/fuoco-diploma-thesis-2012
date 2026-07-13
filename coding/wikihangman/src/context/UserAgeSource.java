import gr.uop.cst.context.base.ContextSource;

public class UserAgeSource extends ContextSource<Integer> {
    
	private ExplicitContextProperties props;
	
    public UserAgeSource() {
	    props = ExplicitContextProperties.getInstance();
    }

	public Integer getValue() {
		return Integer.parseInt(props.getProperty("user.age"));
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
