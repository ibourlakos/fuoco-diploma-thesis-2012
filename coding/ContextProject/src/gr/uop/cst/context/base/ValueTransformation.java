/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gr.uop.cst.context.base;

import java.io.Serializable;

/**
 *
 * @author Ioannis Bourlakos &lt;mi49@uop.gr&gt;
 */
public interface ValueTransformation<T,S> extends Serializable {
    
    public T transform(S sourceValue);
    
}
