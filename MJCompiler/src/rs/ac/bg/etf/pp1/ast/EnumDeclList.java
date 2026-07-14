// generated with ast extension for cup
// version 0.8
// 17/1/2026 20:22:49


package rs.ac.bg.etf.pp1.ast;

public class EnumDeclList implements SyntaxNode {

    private SyntaxNode parent;
    private int line;
    private EnumName EnumName;
    private EnumAssignation EnumAssignation;
    private NextEnDecl NextEnDecl;

    public EnumDeclList (EnumName EnumName, EnumAssignation EnumAssignation, NextEnDecl NextEnDecl) {
        this.EnumName=EnumName;
        if(EnumName!=null) EnumName.setParent(this);
        this.EnumAssignation=EnumAssignation;
        if(EnumAssignation!=null) EnumAssignation.setParent(this);
        this.NextEnDecl=NextEnDecl;
        if(NextEnDecl!=null) NextEnDecl.setParent(this);
    }

    public EnumName getEnumName() {
        return EnumName;
    }

    public void setEnumName(EnumName EnumName) {
        this.EnumName=EnumName;
    }

    public EnumAssignation getEnumAssignation() {
        return EnumAssignation;
    }

    public void setEnumAssignation(EnumAssignation EnumAssignation) {
        this.EnumAssignation=EnumAssignation;
    }

    public NextEnDecl getNextEnDecl() {
        return NextEnDecl;
    }

    public void setNextEnDecl(NextEnDecl NextEnDecl) {
        this.NextEnDecl=NextEnDecl;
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
        if(EnumName!=null) EnumName.accept(visitor);
        if(EnumAssignation!=null) EnumAssignation.accept(visitor);
        if(NextEnDecl!=null) NextEnDecl.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(EnumName!=null) EnumName.traverseTopDown(visitor);
        if(EnumAssignation!=null) EnumAssignation.traverseTopDown(visitor);
        if(NextEnDecl!=null) NextEnDecl.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(EnumName!=null) EnumName.traverseBottomUp(visitor);
        if(EnumAssignation!=null) EnumAssignation.traverseBottomUp(visitor);
        if(NextEnDecl!=null) NextEnDecl.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("EnumDeclList(\n");

        if(EnumName!=null)
            buffer.append(EnumName.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(EnumAssignation!=null)
            buffer.append(EnumAssignation.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(NextEnDecl!=null)
            buffer.append(NextEnDecl.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [EnumDeclList]");
        return buffer.toString();
    }
}
