package gr.uop.cst.context.adaptation;

import java.lang.reflect.Field;

/**
 *
 * @author Ioannis Bourlakos <mi49@uop.gr>
 */
public class AfterWriteFieldAdaptation extends AbstractFieldAdaptation {
    
    public AfterWriteFieldAdaptation(String className, String fieldName, Action action) throws ClassNotFoundException, NoSuchFieldException {
        super(className,fieldName, action);
    }
    
    public AfterWriteFieldAdaptation(Field f, Action action) {
        super(f,action);
    }
    
    @Override
    public void accept(ContextAdaptationGenerator cag) {
        cag.visit(this);
    }
    
}
