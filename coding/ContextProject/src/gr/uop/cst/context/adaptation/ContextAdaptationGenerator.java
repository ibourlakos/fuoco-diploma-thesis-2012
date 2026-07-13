/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gr.uop.cst.context.adaptation;

/**
 *
 * @author jbourlakos
 */
public interface ContextAdaptationGenerator {
    public String getCode();

    public void visit(BeforeWriteFieldAdaptation a);
    
    public void visit(BeforeReadFieldAdaptation a);
    
    public void visit(AfterWriteFieldAdaptation a);
    
    public void visit(AfterReadFieldAdaptation a);
    
    public void visit(AfterCallMethodAdaptation a);
    
    public void visit(AfterExecuteMethodAdaptation a);
    
    public void visit(BeforeCallMethodAdaptation a);
    
    public void visit(BeforeExecuteMethodAdaptation a);
    
    
}
