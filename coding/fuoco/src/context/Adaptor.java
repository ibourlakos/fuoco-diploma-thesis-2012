import gr.uop.cst.context.base.*;
import gr.uop.cst.context.adaptation.*;
import java.lang.reflect.Field;
import static gr.uop.cst.context.adaptation.ContextCondition.*;

public class Adaptor {

    public static void main(String[] args) throws Exception {
    	rule1();
    	rule2();
    }

    public static void rule1() throws Exception {
    
    	/* RULE 1: 
    	if network is not available, 
    	choose word from a specific dictionary 
    	*/
    	
		NetworkAvailabilitySource networkSource = 
		    new NetworkAvailabilitySource();
		
    	ContextProvider<Boolean> networkMissProvider = 
    	    new ContextProvider<Boolean>();
    	    
    	networkMissProvider.addContextSource(
    	    networkSource, 
    	    new ValueTransformation<Boolean,Boolean>() {
        		public Boolean transform(Boolean connected) {
        			return !connected;
        		}
    	});
    	
    	ContextObject<Boolean> netUnavailable = 
    	    ContextObject.newInstance(networkMissProvider, 1000,2000);
       
        // if net is not available...
        ContextCondition<Boolean> ifNetUnavailable = 
            new ContextCondition<Boolean>(netUnavailable, EQUALS, true);
        
        // ...pick a word from a pre-defined dictionary...
        Action getAPredefinedWord = new Action() {
            public void run() {
                String word = RandomWord.getOne();
                System.out.println("No network.");
                System.out.println("The word comes from alternate dictionary.");
                Main.word = word;
            }
        };

        // ...after Main.setWord method
        AfterCallMethodAdaptation getAPredefinedWordAfterSetWord = 
            new AfterCallMethodAdaptation(getAPredefinedWord,"Main","setWord");
        
        // set the rule that combines the logic above
        ContextRule rule = new ContextRule(
            ifNetUnavailable, 
            getAPredefinedWordAfterSetWord
        );
        
    }
   
    public static void rule2() throws Exception {
    
    	/* RULE 2: 
    	if user is less than 10 years old, 
    	choose a word from the "easy" dictionary 
    	*/
    	
		UserAgeSource userAgeSource = new UserAgeSource();

    	ContextProvider<Integer> userAgeProvider = 
    	    new ContextProvider<Integer>();
    	    
    	userAgeProvider.addContextSource(userAgeSource);
    	
    	ContextObject<Integer> userAgeContext = 
    	    ContextObject.newInstance(userAgeProvider, 1000,2000);
       
        // if user is less than 10 y.o.
        ContextCondition<Integer> ifUserLessThan10years = 
            new ContextCondition<Integer>(userAgeContext, LESS_THAN, 10);
        
        // ...pick a word from the easy dictionary...
        Action getAnEasyWord = new Action() {
            public void run() {
                String word = EasyRandomWord.getOne();
                System.out.println("Let's pick an easy word for you!");
                Main.game.setWord(word);
            }
        };

        // ...before play method
        BeforeCallMethodAdaptation getAnEasyWordBeforePlay = 
            new BeforeCallMethodAdaptation(getAnEasyWord,"HangmanGame","play");
        
        // set the rule that combines the logic above
        ContextRule rule = new ContextRule(
            ifUserLessThan10years, 
            getAnEasyWordBeforePlay
        );
        
    	
    }

}
