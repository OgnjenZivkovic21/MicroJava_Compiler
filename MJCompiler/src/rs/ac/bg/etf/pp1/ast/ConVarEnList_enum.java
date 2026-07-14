// generated with ast extension for cup
// version 0.8
// 17/1/2026 20:22:49


package rs.ac.bg.etf.pp1.ast;

public class ConVarEnList_enum extends ConVarEnList {

    private ConVarEnList ConVarEnList;
    private EnumDeclList EnumDeclList;

    public ConVarEnList_enum (ConVarEnList ConVarEnList, EnumDeclList EnumDeclList) {
        this.ConVarEnList=ConVarEnList;
        if(ConVarEnList!=null) ConVarEnList.setParent(this);
        this.EnumDeclList=EnumDeclList;
        if(EnumDeclList!=null) EnumDeclList.setParent(this);
    }

    public ConVarEnList getConVarEnList() {
        return ConVarEnList;
    }

    public void setConVarEnList(ConVarEnList ConVarEnList) {
        this.ConVarEnList=ConVarEnList;
    }

    public EnumDeclList getEnumDeclList() {
        return EnumDeclList;
    }

    public void setEnumDeclList(EnumDeclList EnumDeclList) {
        this.EnumDeclList=EnumDeclList;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(ConVarEnList!=null) ConVarEnList.accept(visitor);
        if(EnumDeclList!=null) EnumDeclList.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(ConVarEnList!=null) ConVarEnList.traverseTopDown(visitor);
        if(EnumDeclList!=null) EnumDeclList.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(ConVarEnList!=null) ConVarEnList.traverseBottomUp(visitor);
        if(EnumDeclList!=null) EnumDeclList.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("ConVarEnList_enum(\n");

        if(ConVarEnList!=null)
            buffer.append(ConVarEnList.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(EnumDeclList!=null)
            buffer.append(EnumDeclList.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [ConVarEnList_enum]");
        return buffer.toString();
    }
}
