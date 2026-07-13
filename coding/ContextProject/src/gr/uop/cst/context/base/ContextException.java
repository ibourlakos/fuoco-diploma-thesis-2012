package gr.uop.cst.context.base;

/**
 * <code>ContextException</code> objects indicate an <code>Exception</code> 
 * during the processes of the <code>gr.uop.cst.context.*</code> packages.
 * 
 * This class serves as a common parent for the exceptions caused in the context
 * platform. It is advised to be properly extended in case of an expansion of 
 * this platform.
 * 
 * @author Ioannis Bourlakos &lt;mi49@uop.gr&gt;
 * @version 0.1
 * @see java.lang.Exception
 * @see gr.uop.cst.context.mechanics.ContextObjectException
 * @see gr.uop.cst.context.mechanics.ContextProviderException
 * @see gr.uop.cst.context.mechanics.ContextSourceException
 * @since 0.1
 */
public class ContextException extends Exception {
    
    /**
     * Creates a default <code>ContextException</code>.
     * @see java.lang.Exception#Exception()
     * @since 0.1
     */
    public ContextException() {
        
    }
    
    /**
     * Creates a <code>ContextException</code>, including a message.
     * @param   msg is the message about the exception.
     * @see java.lang.Exception#Exception(String)
     * @see java.lang.Exception#getMessage()
     * @since 0.1
     */
    public ContextException(String msg) {
        super(msg);
    }
    
}
