// generated with ast extension for cup
// version 0.8
// 17/1/2026 20:22:49


package rs.ac.bg.etf.pp1.ast;

public class Designator_arLen extends Designator {

    private DesignatorArrayLen DesignatorArrayLen;

    public Designator_arLen (DesignatorArrayLen DesignatorArrayLen) {
        this.DesignatorArrayLen=DesignatorArrayLen;
        if(DesignatorArrayLen!=null) DesignatorArrayLen.setParent(this);
    }

    public DesignatorArrayLen getDesignatorArrayLen() {
        return DesignatorArrayLen;
    }

    public void setDesignatorArrayLen(DesignatorArrayLen DesignatorArrayLen) {
        this.DesignatorArrayLen=DesignatorArrayLen;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(DesignatorArrayLen!=null) DesignatorArrayLen.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(DesignatorArrayLen!=null) DesignatorArrayLen.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(DesignatorArrayLen!=null) DesignatorArrayLen.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("Designator_arLen(\n");

        if(DesignatorArrayLen!=null)
            buffer.append(DesignatorArrayLen.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [Designator_arLen]");
        return buffer.toString();
    }
}
