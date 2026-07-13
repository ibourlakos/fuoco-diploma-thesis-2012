/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gr.uop.cst.context.adaptation;

/**
 *
 * @author Ioannis Bourlakos <mi49@uop.gr>
 */
public class ContextAdaptationException extends Exception {

    /**
     * Creates a new instance of <code>ContextAdaptationException</code> without detail message.
     */
    public ContextAdaptationException() {
    }

    /**
     * Constructs an instance of <code>ContextAdaptationException</code> with the specified detail message.
     * @param msg the detail message.
     */
    public ContextAdaptationException(String msg) {
        super(msg);
    }
    
    public ContextAdaptationException(Throwable t) {
        super(t);
    }
}
