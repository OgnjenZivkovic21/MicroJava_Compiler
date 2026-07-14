// generated with ast extension for cup
// version 0.8
// 17/1/2026 20:22:49


package rs.ac.bg.etf.pp1.ast;

public class ConVarEnList_var extends ConVarEnList {

    private ConVarEnList ConVarEnList;
    private VarDeclList VarDeclList;

    public ConVarEnList_var (ConVarEnList ConVarEnList, VarDeclList VarDeclList) {
        this.ConVarEnList=ConVarEnList;
        if(ConVarEnList!=null) ConVarEnList.setParent(this);
        this.VarDeclList=VarDeclList;
        if(VarDeclList!=null) VarDeclList.setParent(this);
    }

    public ConVarEnList getConVarEnList() {
        return ConVarEnList;
    }

    public void setConVarEnList(ConVarEnList ConVarEnList) {
        this.ConVarEnList=ConVarEnList;
    }

    public VarDeclList getVarDeclList() {
        return VarDeclList;
    }

    public void setVarDeclList(VarDeclList VarDeclList) {
        this.VarDeclList=VarDeclList;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(ConVarEnList!=null) ConVarEnList.accept(visitor);
        if(VarDeclList!=null) VarDeclList.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(ConVarEnList!=null) ConVarEnList.traverseTopDown(visitor);
        if(VarDeclList!=null) VarDeclList.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(ConVarEnList!=null) ConVarEnList.traverseBottomUp(visitor);
        if(VarDeclList!=null) VarDeclList.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("ConVarEnList_var(\n");

        if(ConVarEnList!=null)
            buffer.append(ConVarEnList.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(VarDeclList!=null)
            buffer.append(VarDeclList.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [ConVarEnList_var]");
        return buffer.toString();
    }
}
