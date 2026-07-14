// generated with ast extension for cup
// version 0.8
// 17/1/2026 20:22:49


package rs.ac.bg.etf.pp1.ast;

public class Designator_enum extends Designator {

    private DesignatorEnumName DesignatorEnumName;

    public Designator_enum (DesignatorEnumName DesignatorEnumName) {
        this.DesignatorEnumName=DesignatorEnumName;
        if(DesignatorEnumName!=null) DesignatorEnumName.setParent(this);
    }

    public DesignatorEnumName getDesignatorEnumName() {
        return DesignatorEnumName;
    }

    public void setDesignatorEnumName(DesignatorEnumName DesignatorEnumName) {
        this.DesignatorEnumName=DesignatorEnumName;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(DesignatorEnumName!=null) DesignatorEnumName.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(DesignatorEnumName!=null) DesignatorEnumName.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(DesignatorEnumName!=null) DesignatorEnumName.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("Designator_enum(\n");

        if(DesignatorEnumName!=null)
            buffer.append(DesignatorEnumName.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [Designator_enum]");
        return buffer.toString();
    }
}
