package gr.uop.cst.context.adaptation;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/**
 *
 * @author Ioannis Bourlakos <mi49@uop.gr>
 */
public class BeforeCallMethodAdaptation extends AbstractMethodAdaptation {
    
    public BeforeCallMethodAdaptation(Action action, String className, String methodName, String... params) throws ClassNotFoundException, NoSuchFieldException, NoSuchMethodException {
        super(action, className, methodName, params);
    }
    
    public BeforeCallMethodAdaptation(Action action, Method m) {
        super(action,m);
    }
    
    @Override
    public void accept(ContextAdaptationGenerator cag) {
        cag.visit(this);
    }
    
}
