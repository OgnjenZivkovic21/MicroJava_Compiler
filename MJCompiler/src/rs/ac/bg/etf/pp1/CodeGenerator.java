package rs.ac.bg.etf.pp1;

import java.util.Stack;

import java.util.List;
import java.util.ArrayList;

import rs.ac.bg.etf.pp1.ast.*;
import rs.etf.pp1.mj.runtime.Code;
import rs.etf.pp1.symboltable.Tab;
import rs.etf.pp1.symboltable.concepts.Obj;

public class CodeGenerator extends VisitorAdaptor {

	private int mainPc;
	
	public int getMainPc() { return mainPc;}
	
	@Override
	public void visit(MethodNameAndType_void methodNameAndType_void) {
		methodNameAndType_void.obj.setAdr(Code.pc);
		if (methodNameAndType_void.getI1().equalsIgnoreCase("main")) {
			this.mainPc = Code.pc;
		}
		Code.put(Code.enter);
		Code.put(methodNameAndType_void.obj.getLevel());
		Code.put(methodNameAndType_void.obj.getLocalSymbols().size());
		
		
	}
	
	@Override
	public void visit(MethodNameAndType_type methodNameAndType_type) {
		methodNameAndType_type.obj.setAdr(Code.pc);
		Code.put(Code.enter);
		Code.put(methodNameAndType_type.obj.getLevel());
		Code.put(methodNameAndType_type.obj.getLocalSymbols().size());
	}
	
	@Override
	public void visit(MethodDecl methodDecl) {
		Code.put(Code.exit);
		Code.put(Code.return_);
	}
	
	
	
	@Override
	public void visit(FactorSub_num factorSub_num) {
		Code.loadConst(factorSub_num.getN1());
	}
	
	@Override
	public void visit(FactorSub_char factorSub_char) {
		Code.loadConst(factorSub_char.getC1());
	}
	
	@Override
	public void visit(FactorSub_bool factorSub_bool) {
		Code.loadConst(factorSub_bool.getB1());
	}
	
	@Override
	public void visit(FactorSub_des factorSub_des) {
		Code.load(factorSub_des.getDesignator().obj);
		if (factorSub_des.getDesignator() instanceof Designator_arLen) {
			Code.put(Code.arraylength);
		}
	}
	
	@Override
	public void visit(FactorSub_newArr factorSub_newArr) {
		Code.put(Code.newarray);
		if (factorSub_newArr.getType().struct.equals(Tab.charType)) {
			Code.put(0);
		}
		else {
			Code.put(1);
		}
	}
	
	@Override
	public void visit(FactorSub_meth factorySub_meth) {
		if (factorySub_meth.getDesignator().obj.getName().equals("len")) {
			Code.put(Code.arraylength);
		} else if(!factorySub_meth.getDesignator().obj.getName().equals("ord") 
			&& !factorySub_meth.getDesignator().obj.getName().equals("chr")) {
		int offset = factorySub_meth.getDesignator().obj.getAdr() - Code.pc;
		Code.put(Code.call);
		Code.put2(offset);
		}
	}
	
	@Override
	public void visit(Factor factor) {
		if (factor.getUnary() instanceof Unary_minus) {
			Code.put(Code.neg);
		}
	}
	
	@Override
	public void visit(AddopTerms_add addopTerms_add) {
		if (addopTerms_add.getAddop() instanceof Addop_plus) {
			Code.put(Code.add);
		}
		else if(addopTerms_add.getAddop() instanceof Addop_minus) {
			Code.put(Code.sub);
		}
	}
	
	@Override
	public void visit(MulopFactors_more mulopFactors_more) {
		if (mulopFactors_more.getMulop() instanceof Mulop_times) {
			Code.put(Code.mul);
		}
		else if (mulopFactors_more.getMulop() instanceof Mulop_div) {
			Code.put(Code.div);
		}
		else if (mulopFactors_more.getMulop() instanceof Mulop_mod) {
			Code.put(Code.rem);
		}
	}
	
	@Override
	public void visit(DesignatorArrayName designatorArrayName) {
		Code.load(designatorArrayName.obj);
	}
	
	@Override
	public void visit(DesignatorStatement_assign designatorStatement_assign) {
		Code.store(designatorStatement_assign.getDesignator().obj);
	}
	
	@Override
	public void visit(DesignatorStatement_inc designatorStatement_inc) {
		if (designatorStatement_inc.getDesignator().obj.getKind() == Obj.Elem) {
			Code.put(Code.dup2);
		}
		Code.load(designatorStatement_inc.getDesignator().obj);
		Code.loadConst(1);
		Code.put(Code.add);
		Code.store(designatorStatement_inc.getDesignator().obj);
		
	}
	
	@Override
	public void visit(DesignatorStatement_dec designatorStatement_dec) {
		if (designatorStatement_dec.getDesignator().obj.getKind() == Obj.Elem) {
			Code.put(Code.dup2);
		}
		Code.load(designatorStatement_dec.getDesignator().obj);
		Code.loadConst(1);
		Code.put(Code.sub);
		Code.store(designatorStatement_dec.getDesignator().obj);
		
	}
	
	@Override
	public void visit(DesignatorStatement_meth designatorStatement_meth) {
		if (designatorStatement_meth.getDesignator().obj.getName().equals("len")) {
			Code.put(Code.arraylength);
		} else if(!designatorStatement_meth.getDesignator().obj.getName().equals("ord") 
			&& !designatorStatement_meth.getDesignator().obj.getName().equals("chr")){			
			int offset = designatorStatement_meth.getDesignator().obj.getAdr() - Code.pc;
			Code.put(Code.call);
			Code.put2(offset);
		}
	}
	
	@Override
	public void visit(Statement_ret1 statement_ret1) {
		Code.put(Code.exit);
		Code.put(Code.return_);
	}
	
	@Override
	public void visit(Statement_ret2 statement_ret2) {
		Code.put(Code.exit);
		Code.put(Code.return_);
	}
	
	@Override
	public void visit(Statement_print1 statement_print1) {
		Code.loadConst(0);
		if (statement_print1.getExpr().struct.equals(Tab.charType)) {
			Code.put(Code.bprint);
		}
		else {
			Code.put(Code.print);
		}
	}
	
	@Override
	public void visit(Statement_print2 statement_print2) {
		Code.loadConst(statement_print2.getN2());
		if (statement_print2.getExpr().struct.equals(Tab.charType)) {
			Code.put(Code.bprint);
		}
		else {
			Code.put(Code.print);
		}
	}
	
	@Override
	public void visit(Statement_read statement_read) {
		if (statement_read.getDesignator().obj.getType().equals(Tab.charType)) {
			Code.put(Code.bread);
		}
		else {			
			Code.put(Code.read);
		}
		Code.store(statement_read.getDesignator().obj);
	}

	
	//========================================CONDITIONS====================================
	
		private int returnRelop(Relop relop) {
			if(relop instanceof Relop_logEq)
				return Code.eq;
			else if(relop instanceof Relop_logNeq)
				return Code.ne;
			else if(relop instanceof Relop_less)
				return Code.lt;
			else if(relop instanceof Relop_lessEq)
				return Code.le;
			else if(relop instanceof Relop_gr)
				return Code.gt;
			else if(relop instanceof Relop_grEq)
				return Code.ge;
			else
				return 0;
		}
		private Stack<Integer> skipCondFact = new Stack<>();
		private Stack<Integer> skipCondition = new Stack<>();
		private Stack<Integer> skipThen = new Stack<>();
		private Stack<Integer> skipElse = new Stack<>();
		
		@Override
		public void visit(CondFacts_list condFact_expr) {
			Code.loadConst(0);
			Code.putFalseJump(Code.ne, 0);
			skipCondFact.push(Code.pc - 2);
		}
		
		@Override
		public void visit(CondFacts_more condFacts_more) {
			Code.putFalseJump(returnRelop(condFacts_more.getRelop()), 0);
			skipCondFact.push(Code.pc - 2);
		}
		
		@Override
		public void visit(CondTerm condTerm) {
			Code.putJump(0);
			skipCondition.push(Code.pc - 2);
			while(!skipCondFact.empty())
				Code.fixup(skipCondFact.pop());

		}
		
		@Override
		public void visit(Condition condition) {
			
			Code.putJump(0); 
			skipThen.push(Code.pc - 2);
			
			while(!skipCondition.empty())
				Code.fixup(skipCondition.pop());
			
			
		}
	
		@Override
		public void visit(ElseStatement_no elseStmt_no) {
			Code.fixup(skipThen.pop());
		}
		
		@Override
		public void visit(ElseStatement_yes elseStmt_yes) {		
			Code.fixup(skipElse.pop());			
		}

		@Override
		public void visit(Else else_) {			
			Code.putJump(0);
			skipElse.push(Code.pc - 2);
			Code.fixup(skipThen.pop());			
		}
		
		private Stack<List<Integer>> breakJump = new Stack<>();
		
		
		@Override
		public void visit(Statement_break singleStatement_break) {
			Code.putJump(0);
			breakJump.peek().add(Code.pc - 2);
		}

		private Stack<List<Integer>> continueJump = new Stack<>();
		
		@Override
		public void visit(Statement_cont statement_cont ) {
			while(level.peek() > 0) {
				Code.put(Code.pop);
				int temp = level.pop();
				level.push(--temp);
			}
			level.pop();
			Code.putJump(0);
			continueJump.peek().add(Code.pc - 2);
		}
		
		Stack<Integer> updateStack = new Stack<>();
		Stack<Integer> condStack = new Stack<>();
		Stack<Integer> bodyStack = new Stack<>();
		Stack<Integer> level = new Stack<>();
		
		@Override
		public void visit(ForNonTerm forLoop) {
			level.push(0);
			breakJump.push(new ArrayList<Integer>());
			continueJump.push(new ArrayList<Integer>());
		}
		@Override
		public void visit(ForSemi1 forSemi1) {
			condStack.push(Code.pc);
		}
		@Override
		public void visit(ForSemi2 forSemi2) {
			Code.putJump(0);
			bodyStack.push(Code.pc - 2);
			updateStack.push(Code.pc);
		}
		@Override
		public void visit(ForBody forBody) {
			Code.putJump(condStack.pop());
			Code.fixup(bodyStack.pop());
		}
		@Override
		public void visit(Statement_for statement_for) {
			while (!continueJump.peek().isEmpty()) {
				Code.fixup((continueJump.peek().remove(0)));
			}
			Code.putJump(updateStack.pop());
			Code.fixup(skipThen.pop());
			while (!breakJump.peek().isEmpty()) {
				Code.fixup((breakJump.peek().remove(0)));
			}
			breakJump.pop();
			continueJump.pop();
		}
		
		// Alternative switch bookkeeping
		private Stack<ArrayList<Integer>> pendingCaseJumps = new Stack<>();
		private Stack<ArrayList<Integer>> pendingFallthroughJumps = new Stack<>();
		private Stack<Integer> defaultTarget = new Stack<>();

		@Override
		public void visit(SwitchNonTerm sw) {
		    int curr = level.pop();
		    level.push(curr + 1);

		    breakJump.push(new ArrayList<>());
		    pendingCaseJumps.push(new ArrayList<>());
		    pendingFallthroughJumps.push(new ArrayList<>());
		    defaultTarget.push(-1);
		}

		@Override
		public void visit(CaseNum caseNum) {
		    ArrayList<Integer> caseJumps = pendingCaseJumps.peek();
		    ArrayList<Integer> fallJumps = pendingFallthroughJumps.peek();

		    if (!caseJumps.isEmpty()) {
		        int last = caseJumps.remove(caseJumps.size() - 1);
		        Code.fixup(last);
		    }

		    Code.put(Code.dup);
		    Code.loadConst(caseNum.getN1());
		    Code.putFalseJump(Code.eq, 0);

		    if (!fallJumps.isEmpty()) {
		        int prev = fallJumps.remove(fallJumps.size() - 1);
		        Code.fixup(prev);
		    }

		    caseJumps.add(Code.pc - 2);
		}

		@Override
		public void visit(CaseEnd caseEnd) {
		    Code.putJump(0);
		    pendingFallthroughJumps.peek().add(Code.pc - 2);
		}

		@Override
		public void visit(Statement_switch stSwitch) {
		    ArrayList<Integer> unresolvedCases = pendingCaseJumps.pop();
		    for (int adr : unresolvedCases) {
		        Code.fixup(adr);
		    }

		    int defAdr = defaultTarget.pop();
		    if (defAdr != -1) {
		        Code.putJump(defAdr);
		    }

		    ArrayList<Integer> unresolvedFalls = pendingFallthroughJumps.pop();
		    for (int adr : unresolvedFalls) {
		        Code.fixup(adr);
		    }

		    while (!breakJump.peek().isEmpty()) {
		        Code.fixup(breakJump.peek().remove(0));
		    }

		    Code.put(Code.pop);

		    int curr = level.pop();
		    level.push(curr - 1);
		}


		@Override
		public void visit(TernaryColon ternColon) {
			Code.putJump(0);
			skipElse.push(Code.pc - 2);
			Code.fixup(skipThen.pop());
		}
		@Override
		public void visit(Expr_condTerm expr_condTerm) {
			Code.fixup(skipElse.pop());
		}
	
	
	
	
	
	
	
	
	
	
	
}
