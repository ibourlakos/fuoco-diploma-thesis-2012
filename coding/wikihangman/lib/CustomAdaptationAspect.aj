import gr.uop.cst.context.base.*;
import gr.uop.cst.context.adaptation.*;
import gr.uop.cst.context.adaptation.aspectj.*;
import java.io.*;
public aspect CustomAdaptationAspect { 
    /* FIELDS */
    public static final AspectJContextLookup LOOKUP = new AspectJContextLookup();
    public static final ContextRuleInputStream CIS; 
    static {
        try {
            CIS = new ContextRuleInputStream("/tmp/aspectj_8134442376991295312.adaptation.object");
        }catch(Exception ex) {
            throw new RuntimeException(ex);
        }
    }
    /* end of FIELDS */

    /* METHODS */

    private static void loadContextRules() {
        while (true) {
            try {
                ContextRule rule = CIS.readContextRule();
                LOOKUP.register(rule);
            }
            catch(EOFException ignored) {
                break;
            }
            catch(IOException ex) {
                throw new RuntimeException(ex);
            }
            catch(ClassNotFoundException ex) {
                throw new RuntimeException(ex);
            }
        }
    }

    /* end of METHODS */

    /* MAIN EXECUTION POINTCUT */
    pointcut mainExecution(String[] args) : 
        execution(* Main.main(String[])) && args(args);

    /* end of MAIN EXECUTION POINTCUT */

    /* BEFORE MAIN ADVICE */
    before(String[] args) : mainExecution(args) {
        // do things before main executes
        loadContextRules();
    }
    /* end of BEFORE MAIN ADVICE */

    /* AFTER MAIN ADVICE */
    after(String[] args) : mainExecution(args) {
        // do things after main executes
        ContextObject.deactivateAllInstances();
    }
    /* end of AFTER MAIN ADVICE */

    pointcut AfterCallMethodAdaptation_Main_setWord():
        call(* Main.setWord(..));
    after() : AfterCallMethodAdaptation_Main_setWord() { 
        ContextRule rule = LOOKUP.getRuleFor("AfterCallMethodAdaptation_Main_setWord");
        if (rule == null) throw new RuntimeException("Rule " + rule + " is not present.");
        if (rule.isActive()) {
            Action a = LOOKUP.getActionFor("AfterCallMethodAdaptation_Main_setWord");
            if (a == null) throw new RuntimeException("Action for rule "+rule+"is not present.");
            a.run();
        }
    }
    pointcut BeforeCallMethodAdaptation_HangmanGame_play():
        call(* HangmanGame.play(..));
    before() : BeforeCallMethodAdaptation_HangmanGame_play() { 
        ContextRule rule = LOOKUP.getRuleFor("BeforeCallMethodAdaptation_HangmanGame_play");
        if (rule == null) throw new RuntimeException("Rule " + rule + " is not present.");
        if (rule.isActive()) {
            Action a = LOOKUP.getActionFor("BeforeCallMethodAdaptation_HangmanGame_play");
            if (a == null) throw new RuntimeException("Action for rule "+rule+"is not present.");
            a.run();
        }
    }
}
