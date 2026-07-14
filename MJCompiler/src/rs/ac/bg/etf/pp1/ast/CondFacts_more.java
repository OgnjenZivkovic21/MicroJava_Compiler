// generated with ast extension for cup
// version 0.8
// 17/1/2026 20:22:49


package rs.ac.bg.etf.pp1.ast;

public class CondFacts_more extends CondFacts {

    private AddopTerms AddopTerms;
    private Relop Relop;
    private AddopTerms AddopTerms1;

    public CondFacts_more (AddopTerms AddopTerms, Relop Relop, AddopTerms AddopTerms1) {
        this.AddopTerms=AddopTerms;
        if(AddopTerms!=null) AddopTerms.setParent(this);
        this.Relop=Relop;
        if(Relop!=null) Relop.setParent(this);
        this.AddopTerms1=AddopTerms1;
        if(AddopTerms1!=null) AddopTerms1.setParent(this);
    }

    public AddopTerms getAddopTerms() {
        return AddopTerms;
    }

    public void setAddopTerms(AddopTerms AddopTerms) {
        this.AddopTerms=AddopTerms;
    }

    public Relop getRelop() {
        return Relop;
    }

    public void setRelop(Relop Relop) {
        this.Relop=Relop;
    }

    public AddopTerms getAddopTerms1() {
        return AddopTerms1;
    }

    public void setAddopTerms1(AddopTerms AddopTerms1) {
        this.AddopTerms1=AddopTerms1;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(AddopTerms!=null) AddopTerms.accept(visitor);
        if(Relop!=null) Relop.accept(visitor);
        if(AddopTerms1!=null) AddopTerms1.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(AddopTerms!=null) AddopTerms.traverseTopDown(visitor);
        if(Relop!=null) Relop.traverseTopDown(visitor);
        if(AddopTerms1!=null) AddopTerms1.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(AddopTerms!=null) AddopTerms.traverseBottomUp(visitor);
        if(Relop!=null) Relop.traverseBottomUp(visitor);
        if(AddopTerms1!=null) AddopTerms1.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("CondFacts_more(\n");

        if(AddopTerms!=null)
            buffer.append(AddopTerms.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(Relop!=null)
            buffer.append(Relop.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(AddopTerms1!=null)
            buffer.append(AddopTerms1.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [CondFacts_more]");
        return buffer.toString();
    }
}
