import gr.uop.cst.context.adaptation.aspectj.*;
import gr.uop.cst.context.adaptation.*;
import gr.uop.cst.context.base.ContextObject;
import java.util.ArrayList;

public aspect AdaptationFactoryAspect {

    private static AspectJContextAdaptationGenerator GENERATOR;
    private static ContextRuleOutputStream CONTEXT_OUTPUT;

    pointcut mainExecution() :
        execution(* Adaptor.main(String[]));

    void around() : mainExecution() {
        try {
            CONTEXT_OUTPUT = new ContextRuleOutputStream();
            GENERATOR = new AspectJContextAdaptationGenerator(CONTEXT_OUTPUT.getFilename());
        } catch(Exception ex) {
            throw new RuntimeException(ex);
        }
        
        proceed();
        
        try {
            CONTEXT_OUTPUT.close();
        } catch(RuntimeException ex) {
            throw ex;
        } catch(Exception ex) {
            throw new RuntimeException(ex);
        }
        String contextFile = CONTEXT_OUTPUT.getFilename();
        String codeFile = GENERATOR.saveCode();
        //System.out.println("AspectJ adaptation code saved.");
//            System.out.println(contextFile);
        System.out.println(codeFile);
        ContextObject.deactivateAllInstances();
        //System.out.println("Conditions are shut.");
        System.exit(0);
    }


    pointcut ruleConstruction(ContextCondition cond, ContextAdaptation adapt) :
        call(ContextRule.new(..)) && args(cond,adapt);

    after(ContextCondition cond, ContextAdaptation adapt) returning (ContextRule cr) : 
        ruleConstruction(cond,adapt) {
        try {
            //System.out.println("New adaptation: " + adapt.getClass().getName());
            GENERATOR.visit(adapt);
            CONTEXT_OUTPUT.writeContextRule(cr);
        } catch(Exception ex) {
            throw new RuntimeException(ex);
        }
    }        
}
