// generated with ast extension for cup
// version 0.8
// 17/1/2026 20:22:49


package rs.ac.bg.etf.pp1.ast;

public class CondTermsOR_more extends CondTermsOR {

    private CondTermsOR CondTermsOR;
    private CondTerm CondTerm;

    public CondTermsOR_more (CondTermsOR CondTermsOR, CondTerm CondTerm) {
        this.CondTermsOR=CondTermsOR;
        if(CondTermsOR!=null) CondTermsOR.setParent(this);
        this.CondTerm=CondTerm;
        if(CondTerm!=null) CondTerm.setParent(this);
    }

    public CondTermsOR getCondTermsOR() {
        return CondTermsOR;
    }

    public void setCondTermsOR(CondTermsOR CondTermsOR) {
        this.CondTermsOR=CondTermsOR;
    }

    public CondTerm getCondTerm() {
        return CondTerm;
    }

    public void setCondTerm(CondTerm CondTerm) {
        this.CondTerm=CondTerm;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(CondTermsOR!=null) CondTermsOR.accept(visitor);
        if(CondTerm!=null) CondTerm.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(CondTermsOR!=null) CondTermsOR.traverseTopDown(visitor);
        if(CondTerm!=null) CondTerm.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(CondTermsOR!=null) CondTermsOR.traverseBottomUp(visitor);
        if(CondTerm!=null) CondTerm.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("CondTermsOR_more(\n");

        if(CondTermsOR!=null)
            buffer.append(CondTermsOR.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(CondTerm!=null)
            buffer.append(CondTerm.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [CondTermsOR_more]");
        return buffer.toString();
    }
}
