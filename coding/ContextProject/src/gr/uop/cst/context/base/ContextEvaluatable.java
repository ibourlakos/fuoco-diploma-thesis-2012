package gr.uop.cst.context.base;

import java.io.Serializable;

/**
 *
 * @author Ioannis Bourlakos <mi49@uop.gr>
 */
public interface ContextEvaluatable<T> extends Serializable {
    
    T getCurrentValue() throws ContextEvaluationException;
    
    ContextValueStatus getCurrentValueStatus();

    void addContextValueListener(ContextValueListener<T> l);

    void removeContextValueListener(ContextValueListener<T> l);
    
}
