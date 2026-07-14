// generated with ast extension for cup
// version 0.8
// 17/1/2026 20:22:49


package rs.ac.bg.etf.pp1.ast;

public class Program implements SyntaxNode {

    private SyntaxNode parent;
    private int line;
    private ProgramName ProgramName;
    private ConVarEnList ConVarEnList;
    private MethodsList MethodsList;

    public Program (ProgramName ProgramName, ConVarEnList ConVarEnList, MethodsList MethodsList) {
        this.ProgramName=ProgramName;
        if(ProgramName!=null) ProgramName.setParent(this);
        this.ConVarEnList=ConVarEnList;
        if(ConVarEnList!=null) ConVarEnList.setParent(this);
        this.MethodsList=MethodsList;
        if(MethodsList!=null) MethodsList.setParent(this);
    }

    public ProgramName getProgramName() {
        return ProgramName;
    }

    public void setProgramName(ProgramName ProgramName) {
        this.ProgramName=ProgramName;
    }

    public ConVarEnList getConVarEnList() {
        return ConVarEnList;
    }

    public void setConVarEnList(ConVarEnList ConVarEnList) {
        this.ConVarEnList=ConVarEnList;
    }

    public MethodsList getMethodsList() {
        return MethodsList;
    }

    public void setMethodsList(MethodsList MethodsList) {
        this.MethodsList=MethodsList;
    }

    public SyntaxNode getParent() {
        return parent;
    }

    public void setParent(SyntaxNode parent) {
        this.parent=parent;
    }

    public int getLine() {
        return line;
    }

    public void setLine(int line) {
        this.line=line;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(ProgramName!=null) ProgramName.accept(visitor);
        if(ConVarEnList!=null) ConVarEnList.accept(visitor);
        if(MethodsList!=null) MethodsList.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(ProgramName!=null) ProgramName.traverseTopDown(visitor);
        if(ConVarEnList!=null) ConVarEnList.traverseTopDown(visitor);
        if(MethodsList!=null) MethodsList.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(ProgramName!=null) ProgramName.traverseBottomUp(visitor);
        if(ConVarEnList!=null) ConVarEnList.traverseBottomUp(visitor);
        if(MethodsList!=null) MethodsList.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("Program(\n");

        if(ProgramName!=null)
            buffer.append(ProgramName.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ConVarEnList!=null)
            buffer.append(ConVarEnList.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(MethodsList!=null)
            buffer.append(MethodsList.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [Program]");
        return buffer.toString();
    }
}
