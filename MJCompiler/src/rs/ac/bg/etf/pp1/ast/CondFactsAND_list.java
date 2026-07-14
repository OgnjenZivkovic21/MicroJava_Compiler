// generated with ast extension for cup
// version 0.8
// 17/1/2026 20:22:49


package rs.ac.bg.etf.pp1.ast;

public class CondFactsAND_list extends CondFactsAND {

    private CondFacts CondFacts;

    public CondFactsAND_list (CondFacts CondFacts) {
        this.CondFacts=CondFacts;
        if(CondFacts!=null) CondFacts.setParent(this);
    }

    public CondFacts getCondFacts() {
        return CondFacts;
    }

    public void setCondFacts(CondFacts CondFacts) {
        this.CondFacts=CondFacts;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(CondFacts!=null) CondFacts.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(CondFacts!=null) CondFacts.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(CondFacts!=null) CondFacts.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("CondFactsAND_list(\n");

        if(CondFacts!=null)
            buffer.append(CondFacts.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [CondFactsAND_list]");
        return buffer.toString();
    }
}
