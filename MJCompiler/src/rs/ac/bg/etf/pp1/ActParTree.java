package rs.ac.bg.etf.pp1;


import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

import rs.ac.bg.etf.pp1.ast.*;
import rs.etf.pp1.symboltable.concepts.Struct;

public class ActParTree  extends VisitorAdaptor{
	
	List<Struct> ActParsTop;
	Stack<List<Struct>> stackOfLists = new Stack<>();
	
	@Override
	public void visit(ActParsBegin actParsBegin) {
		stackOfLists.push(new ArrayList<Struct>());
	}
	
	@Override
	public void visit(ActPar actPar) {
		stackOfLists.peek().add(actPar.getExpr().struct);
	}
	
	@Override
	public void visit(ActParList_rec actParList_rec) {
		ActParsTop = stackOfLists.pop();
	}
	
	@Override
	public void visit(ActParList_e actParList_e) {
		ActParsTop = stackOfLists.pop();
	}
}
