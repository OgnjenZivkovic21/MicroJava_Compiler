// generated with ast extension for cup
// version 0.8
// 17/1/2026 20:22:49


package rs.ac.bg.etf.pp1.ast;

public class NextFormPar_comma extends NextFormPar {

    private FormPar FormPar;
    private NextFormPar NextFormPar;

    public NextFormPar_comma (FormPar FormPar, NextFormPar NextFormPar) {
        this.FormPar=FormPar;
        if(FormPar!=null) FormPar.setParent(this);
        this.NextFormPar=NextFormPar;
        if(NextFormPar!=null) NextFormPar.setParent(this);
    }

    public FormPar getFormPar() {
        return FormPar;
    }

    public void setFormPar(FormPar FormPar) {
        this.FormPar=FormPar;
    }

    public NextFormPar getNextFormPar() {
        return NextFormPar;
    }

    public void setNextFormPar(NextFormPar NextFormPar) {
        this.NextFormPar=NextFormPar;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(FormPar!=null) FormPar.accept(visitor);
        if(NextFormPar!=null) NextFormPar.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(FormPar!=null) FormPar.traverseTopDown(visitor);
        if(NextFormPar!=null) NextFormPar.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(FormPar!=null) FormPar.traverseBottomUp(visitor);
        if(NextFormPar!=null) NextFormPar.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("NextFormPar_comma(\n");

        if(FormPar!=null)
            buffer.append(FormPar.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(NextFormPar!=null)
            buffer.append(NextFormPar.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [NextFormPar_comma]");
        return buffer.toString();
    }
}
