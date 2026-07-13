/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gr.uop.cst.context.base;

/**
 *
 * @author Ioannis Bourlakos &lt;mi49@uop.gr&gt;
 */
class ContextProviderUnavailableException extends ContextProviderException {

    public ContextProviderUnavailableException() {
    }

    ContextProviderUnavailableException(String msg) {
        super(msg);
    }
    
}
