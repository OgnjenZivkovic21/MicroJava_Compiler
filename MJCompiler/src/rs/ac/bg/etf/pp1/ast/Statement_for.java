// generated with ast extension for cup
// version 0.8
// 17/1/2026 20:22:49


package rs.ac.bg.etf.pp1.ast;

public class Statement_for extends Statement {

    private ForNonTerm ForNonTerm;
    private ForDesigStat ForDesigStat;
    private ForSemi1 ForSemi1;
    private ConditionsFor ConditionsFor;
    private ForSemi2 ForSemi2;
    private ForDesigStat ForDesigStat1;
    private ForBody ForBody;
    private Statement Statement;

    public Statement_for (ForNonTerm ForNonTerm, ForDesigStat ForDesigStat, ForSemi1 ForSemi1, ConditionsFor ConditionsFor, ForSemi2 ForSemi2, ForDesigStat ForDesigStat1, ForBody ForBody, Statement Statement) {
        this.ForNonTerm=ForNonTerm;
        if(ForNonTerm!=null) ForNonTerm.setParent(this);
        this.ForDesigStat=ForDesigStat;
        if(ForDesigStat!=null) ForDesigStat.setParent(this);
        this.ForSemi1=ForSemi1;
        if(ForSemi1!=null) ForSemi1.setParent(this);
        this.ConditionsFor=ConditionsFor;
        if(ConditionsFor!=null) ConditionsFor.setParent(this);
        this.ForSemi2=ForSemi2;
        if(ForSemi2!=null) ForSemi2.setParent(this);
        this.ForDesigStat1=ForDesigStat1;
        if(ForDesigStat1!=null) ForDesigStat1.setParent(this);
        this.ForBody=ForBody;
        if(ForBody!=null) ForBody.setParent(this);
        this.Statement=Statement;
        if(Statement!=null) Statement.setParent(this);
    }

    public ForNonTerm getForNonTerm() {
        return ForNonTerm;
    }

    public void setForNonTerm(ForNonTerm ForNonTerm) {
        this.ForNonTerm=ForNonTerm;
    }

    public ForDesigStat getForDesigStat() {
        return ForDesigStat;
    }

    public void setForDesigStat(ForDesigStat ForDesigStat) {
        this.ForDesigStat=ForDesigStat;
    }

    public ForSemi1 getForSemi1() {
        return ForSemi1;
    }

    public void setForSemi1(ForSemi1 ForSemi1) {
        this.ForSemi1=ForSemi1;
    }

    public ConditionsFor getConditionsFor() {
        return ConditionsFor;
    }

    public void setConditionsFor(ConditionsFor ConditionsFor) {
        this.ConditionsFor=ConditionsFor;
    }

    public ForSemi2 getForSemi2() {
        return ForSemi2;
    }

    public void setForSemi2(ForSemi2 ForSemi2) {
        this.ForSemi2=ForSemi2;
    }

    public ForDesigStat getForDesigStat1() {
        return ForDesigStat1;
    }

    public void setForDesigStat1(ForDesigStat ForDesigStat1) {
        this.ForDesigStat1=ForDesigStat1;
    }

    public ForBody getForBody() {
        return ForBody;
    }

    public void setForBody(ForBody ForBody) {
        this.ForBody=ForBody;
    }

    public Statement getStatement() {
        return Statement;
    }

    public void setStatement(Statement Statement) {
        this.Statement=Statement;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(ForNonTerm!=null) ForNonTerm.accept(visitor);
        if(ForDesigStat!=null) ForDesigStat.accept(visitor);
        if(ForSemi1!=null) ForSemi1.accept(visitor);
        if(ConditionsFor!=null) ConditionsFor.accept(visitor);
        if(ForSemi2!=null) ForSemi2.accept(visitor);
        if(ForDesigStat1!=null) ForDesigStat1.accept(visitor);
        if(ForBody!=null) ForBody.accept(visitor);
        if(Statement!=null) Statement.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(ForNonTerm!=null) ForNonTerm.traverseTopDown(visitor);
        if(ForDesigStat!=null) ForDesigStat.traverseTopDown(visitor);
        if(ForSemi1!=null) ForSemi1.traverseTopDown(visitor);
        if(ConditionsFor!=null) ConditionsFor.traverseTopDown(visitor);
        if(ForSemi2!=null) ForSemi2.traverseTopDown(visitor);
        if(ForDesigStat1!=null) ForDesigStat1.traverseTopDown(visitor);
        if(ForBody!=null) ForBody.traverseTopDown(visitor);
        if(Statement!=null) Statement.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(ForNonTerm!=null) ForNonTerm.traverseBottomUp(visitor);
        if(ForDesigStat!=null) ForDesigStat.traverseBottomUp(visitor);
        if(ForSemi1!=null) ForSemi1.traverseBottomUp(visitor);
        if(ConditionsFor!=null) ConditionsFor.traverseBottomUp(visitor);
        if(ForSemi2!=null) ForSemi2.traverseBottomUp(visitor);
        if(ForDesigStat1!=null) ForDesigStat1.traverseBottomUp(visitor);
        if(ForBody!=null) ForBody.traverseBottomUp(visitor);
        if(Statement!=null) Statement.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("Statement_for(\n");

        if(ForNonTerm!=null)
            buffer.append(ForNonTerm.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ForDesigStat!=null)
            buffer.append(ForDesigStat.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ForSemi1!=null)
            buffer.append(ForSemi1.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ConditionsFor!=null)
            buffer.append(ConditionsFor.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ForSemi2!=null)
            buffer.append(ForSemi2.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ForDesigStat1!=null)
            buffer.append(ForDesigStat1.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ForBody!=null)
            buffer.append(ForBody.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(Statement!=null)
            buffer.append(Statement.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [Statement_for]");
        return buffer.toString();
    }
}
