// generated with ast extension for cup
// version 0.8
// 17/1/2026 20:22:49


package rs.ac.bg.etf.pp1.ast;

public class CondFactsAND_more extends CondFactsAND {

    private CondFactsAND CondFactsAND;
    private CondFacts CondFacts;

    public CondFactsAND_more (CondFactsAND CondFactsAND, CondFacts CondFacts) {
        this.CondFactsAND=CondFactsAND;
        if(CondFactsAND!=null) CondFactsAND.setParent(this);
        this.CondFacts=CondFacts;
        if(CondFacts!=null) CondFacts.setParent(this);
    }

    public CondFactsAND getCondFactsAND() {
        return CondFactsAND;
    }

    public void setCondFactsAND(CondFactsAND CondFactsAND) {
        this.CondFactsAND=CondFactsAND;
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
        if(CondFactsAND!=null) CondFactsAND.accept(visitor);
        if(CondFacts!=null) CondFacts.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(CondFactsAND!=null) CondFactsAND.traverseTopDown(visitor);
        if(CondFacts!=null) CondFacts.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(CondFactsAND!=null) CondFactsAND.traverseBottomUp(visitor);
        if(CondFacts!=null) CondFacts.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("CondFactsAND_more(\n");

        if(CondFactsAND!=null)
            buffer.append(CondFactsAND.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(CondFacts!=null)
            buffer.append(CondFacts.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [CondFactsAND_more]");
        return buffer.toString();
    }
}
