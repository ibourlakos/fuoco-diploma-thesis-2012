package gr.uop.cst.context.adaptation;

import gr.uop.cst.context.base.ContextValueListener;

/**
 *
 * @author Ioannis Bourlakos <mi49@uop.gr>
 */


public interface ContextConditionListener extends ContextValueListener<Boolean> {
    void valueIsTrue(ContextConditionEvent evt);
    void valueIsFalse(ContextConditionEvent evt);
    void valueNegated(ContextConditionEvent evt);
    void valueIsUnknown(ContextConditionEvent evt);
}
