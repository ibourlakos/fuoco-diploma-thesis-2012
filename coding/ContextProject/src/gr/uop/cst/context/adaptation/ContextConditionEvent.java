package gr.uop.cst.context.adaptation;

import gr.uop.cst.context.base.ContextValueEvent;


/**
 *
 * @author Ioannis Bourlakos <mi49@uop.gr>
 */
public class ContextConditionEvent extends ContextValueEvent<Boolean> {
    public ContextConditionEvent(ContextCondition source) {
        super(source);
    }
}
