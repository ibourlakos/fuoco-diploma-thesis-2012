/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gr.uop.cst.context.base;

import java.io.Serializable;
import java.util.EventObject;

/**
 *
 * @author Ioannis Bourlakos &lt;mi49@uop.gr&gt;
 */
public abstract class ContextEvent extends EventObject implements Serializable {
    
    public ContextEvent(ContextEvaluatable source) {
        super(source);
    }
    
    @Override
    public ContextEvaluatable getSource() {
        return (ContextEvaluatable)super.getSource();
    }
    
}
