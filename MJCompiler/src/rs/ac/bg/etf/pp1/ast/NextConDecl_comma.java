// generated with ast extension for cup
// version 0.8
// 17/1/2026 20:22:49


package rs.ac.bg.etf.pp1.ast;

public class NextConDecl_comma extends NextConDecl {

    private ConDecl ConDecl;
    private NextConDecl NextConDecl;

    public NextConDecl_comma (ConDecl ConDecl, NextConDecl NextConDecl) {
        this.ConDecl=ConDecl;
        if(ConDecl!=null) ConDecl.setParent(this);
        this.NextConDecl=NextConDecl;
        if(NextConDecl!=null) NextConDecl.setParent(this);
    }

    public ConDecl getConDecl() {
        return ConDecl;
    }

    public void setConDecl(ConDecl ConDecl) {
        this.ConDecl=ConDecl;
    }

    public NextConDecl getNextConDecl() {
        return NextConDecl;
    }

    public void setNextConDecl(NextConDecl NextConDecl) {
        this.NextConDecl=NextConDecl;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(ConDecl!=null) ConDecl.accept(visitor);
        if(NextConDecl!=null) NextConDecl.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(ConDecl!=null) ConDecl.traverseTopDown(visitor);
        if(NextConDecl!=null) NextConDecl.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(ConDecl!=null) ConDecl.traverseBottomUp(visitor);
        if(NextConDecl!=null) NextConDecl.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("NextConDecl_comma(\n");

        if(ConDecl!=null)
            buffer.append(ConDecl.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(NextConDecl!=null)
            buffer.append(NextConDecl.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [NextConDecl_comma]");
        return buffer.toString();
    }
}
