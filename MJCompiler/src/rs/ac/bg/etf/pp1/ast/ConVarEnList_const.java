// generated with ast extension for cup
// version 0.8
// 17/1/2026 20:22:49


package rs.ac.bg.etf.pp1.ast;

public class ConVarEnList_const extends ConVarEnList {

    private ConVarEnList ConVarEnList;
    private ConDeclList ConDeclList;

    public ConVarEnList_const (ConVarEnList ConVarEnList, ConDeclList ConDeclList) {
        this.ConVarEnList=ConVarEnList;
        if(ConVarEnList!=null) ConVarEnList.setParent(this);
        this.ConDeclList=ConDeclList;
        if(ConDeclList!=null) ConDeclList.setParent(this);
    }

    public ConVarEnList getConVarEnList() {
        return ConVarEnList;
    }

    public void setConVarEnList(ConVarEnList ConVarEnList) {
        this.ConVarEnList=ConVarEnList;
    }

    public ConDeclList getConDeclList() {
        return ConDeclList;
    }

    public void setConDeclList(ConDeclList ConDeclList) {
        this.ConDeclList=ConDeclList;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(ConVarEnList!=null) ConVarEnList.accept(visitor);
        if(ConDeclList!=null) ConDeclList.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(ConVarEnList!=null) ConVarEnList.traverseTopDown(visitor);
        if(ConDeclList!=null) ConDeclList.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(ConVarEnList!=null) ConVarEnList.traverseBottomUp(visitor);
        if(ConDeclList!=null) ConDeclList.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("ConVarEnList_const(\n");

        if(ConVarEnList!=null)
            buffer.append(ConVarEnList.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ConDeclList!=null)
            buffer.append(ConDeclList.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [ConVarEnList_const]");
        return buffer.toString();
    }
}
