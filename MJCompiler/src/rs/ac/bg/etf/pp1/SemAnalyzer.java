package rs.ac.bg.etf.pp1;

import java.util.ArrayList;

import org.apache.log4j.Logger;

import java.util.List;

import rs.ac.bg.etf.pp1.ast.*;
import rs.etf.pp1.symboltable.Tab;
import rs.etf.pp1.symboltable.concepts.Obj;
import rs.etf.pp1.symboltable.concepts.Struct;
import rs.etf.pp1.symboltable.factory.SymbolTableFactory;
import rs.etf.pp1.symboltable.structure.SymbolDataStructure;

public class SemAnalyzer extends VisitorAdaptor {
	
	
	private boolean errorDetected = false;
	Logger log = Logger.getLogger(getClass());
	private Obj currentProgram;
	private Struct currentType;
	private int constant;
	private Struct constantType;
	private Struct boolType = Tab.find("bool").getType();
	private Obj currentMethod;
	private boolean mainHappened = false;
	
	ArrayList<Integer> enumIDlist = new ArrayList<Integer>();
	private boolean retHappened;
	static int enumID = 0;
	private int loopCnt = 0;
	private int swCnt = 0;
	List<Struct> ActPars = new ArrayList<>();
	List<Integer> SwitchBranches = new ArrayList<>();
	private SymbolDataStructure enumValues;
	private Obj enumObj;
	private Struct currentEnumStruct;
	private int currentEnumValue;
	int nVars;
	private Obj mainMethod;
	
	public void report_error(String message, SyntaxNode info) {
		errorDetected = true;
	    StringBuilder err = new StringBuilder(message);
	    int line = (info != null) ? info.getLine() : 0;
	    if (line > 0)
	        err.append(" na liniji ").append(line);
	    log.info(err.toString());
	}
	
	public void report_info(String message, SyntaxNode info) {
	    StringBuilder msg = new StringBuilder(message);
	    int line = (info != null) ? info.getLine() : 0;
	    if (line > 0)
	        msg.append(" na liniji ").append(line);
	    log.info(msg.toString());
	}

	public boolean passed() {
	    return !errorDetected;
	}

	/* SEMANTIC PASS CODE */
	@Override
	public void visit(ProgramName programName) {
		currentProgram = Tab.insert(Obj.Prog, programName.getI1(), Tab.noType);
		Tab.openScope();
	}
	
	@Override
	public void visit(Program program) {
		nVars = Tab.currentScope.getnVars();
		Tab.chainLocalSymbols(currentProgram);
		Tab.closeScope();
		currentProgram = null;
		if (!mainHappened) {
			report_error("Nije definisana main metoda.", program);
		}
	}
	
	 @Override
	public void visit(ConDecl conDecl) {
		 Obj conObj = Tab.find(conDecl.getI1());
		 if (conObj != Tab.noObj) {
			report_error("Visestruka deinicija konstante: " + conDecl.getI1(), conDecl);
		}
		 else {
			 if (constantType.assignableTo(currentType)) {
				conObj = Tab.insert(Obj.Con, conDecl.getI1(), currentType);
				conObj.setAdr(constant);
			}
			 else {
				 report_error("Neadekvatna dodela konstanti: " + conDecl.getI1(), conDecl);
			 }
				
		}
		
	 }
	
	@Override
	public void visit(Type type) {
		Obj typeObj = Tab.find(type.getI1());
		if (typeObj == Tab.noObj) {
			report_error("Nepostojeci tip podatka: " + type.getI1(), type);
			currentType = Tab.noType;
		}
		else if (typeObj.getKind() != Obj.Type) {
			report_error("Neadekvatan tip podatka: " + type.getI1(), type);
			type.struct = currentType = Tab.noType;
		}
		else
			type.struct = currentType = typeObj.getType();
	}
	
	@Override
	public void visit(ConstType_n constType_n) {
		constant = constType_n.getN1();
		constantType = Tab.intType;
	}
	
	@Override
	public void visit(ConstType_b constType_b) {
		constant = constType_b.getB1();
		constantType = boolType;
	}
	
	@Override
	public void visit(ConstType_c constType_c) {
		constant = constType_c.getC1();
		constantType = Tab.charType;
	}
//	================================== VARS =======================================================
	@Override
	public void visit(VarDecl_var varDecl_var) {
		Obj varObj = null;
		if (currentMethod == null) {
			varObj = Tab.find(varDecl_var.getI1());
		}
		else
			varObj = Tab.currentScope.findSymbol(varDecl_var.getI1());
 
		
		if (varObj == null || varObj == Tab.noObj) {
			if (currentType.getKind() == Struct.Enum) {
				varObj = Tab.insert(Obj.Var, varDecl_var.getI1(), Tab.intType);
			}
			else {
				varObj = Tab.insert(Obj.Var, varDecl_var.getI1(), currentType);
			}
		}
		
		else {
			report_error("Visestruka deinicija varijable: " + varDecl_var.getI1(), varDecl_var);		
		}
	}
	
	@Override
	public void visit(VarDecl_array varDecl_array) {
		Obj varObj = null;
		if (currentMethod == null) {
			varObj = Tab.find(varDecl_array.getI1());
		}
		else
			varObj = Tab.currentScope.findSymbol(varDecl_array.getI1());
 
		if (varObj == null || varObj == Tab.noObj) {
			varObj = Tab.insert(Obj.Var, varDecl_array.getI1(), new Struct(Struct.Array, currentType));
			}
		else {
			report_error("Visestruka deinicija varijable: " + varDecl_array.getI1(), varDecl_array);		
		}
	}
	// ====================================== METODE ===========================================
	
	
	@Override
	public void visit(MethodNameAndType_void methodNameAndType_void) {
		currentMethod = Tab.insert(Obj.Meth, methodNameAndType_void.getI1(), Tab.noType);

		if (methodNameAndType_void.getI1().equalsIgnoreCase("main")) {

			mainMethod = currentMethod;
			mainHappened = true;
		} 
		methodNameAndType_void.obj = currentMethod;
		Tab.openScope();
	}
	
	@Override
	public void visit(MethodNameAndType_type methodNameAndType_type) {
		methodNameAndType_type.obj = currentMethod = Tab.insert(Obj.Meth, methodNameAndType_type.getI2(), currentType); 
		Tab.openScope();
	}
	
	@Override
	public void visit(MethodDecl methodDecl) {
		Tab.chainLocalSymbols(currentMethod);
		Tab.closeScope();
		if (currentMethod.getType() != Tab.noType && !retHappened) {
			report_error("Fali return u metodi: " + currentMethod.getName(), methodDecl);
		}
		currentMethod = null;
		retHappened = false;
	}
	
	@Override

	public void visit(FormPar_var formPar_var) {
		Obj varObj = null;
		if (currentMethod == null) {
			report_error("Semanticka greska. [FormPar_var]", formPar_var);
		} else
			varObj = Tab.currentScope().findSymbol(formPar_var.getI2());
		if (varObj == null || varObj == Tab.noObj) {
			varObj = Tab.insert(Obj.Var, formPar_var.getI2(), currentType);
			varObj.setFpPos(1);
			currentMethod.setLevel(currentMethod.getLevel()+1);
		} else {
			report_error("Dvostruka definicija formalnog parametra: " + formPar_var.getI2(), formPar_var);
		}
	}

	/*========================================ENUM===================================*/
	
	@Override
	public void visit(EnumName enumName) {
		enumObj = Tab.find(enumName.getI1());
		if (enumObj != Tab.noObj) {
			report_error("Visestruka deinicija enuma: " + enumName.getI1(), enumName);
		} else {
			currentEnumStruct = new Struct(Struct.Enum, Tab.intType);
			enumObj = Tab.insert(Obj.Type, enumName.getI1(), currentEnumStruct);
			enumValues = SymbolTableFactory.instance().createSymbolTableDataStructure();
			currentEnumValue = 0;
			}
	}
	
	@Override
	public void visit(EnumDeclList enumDeclList) {
		if (enumObj == null) {
			report_error("Enum nije deklarisan", enumDeclList);
		} else {
			currentEnumStruct.setMembers(enumValues);
		}
		
	}
	

	
	@Override
	public void visit(EnumAssignation_noNum enumAssignation_noNum) {
		if (enumObj == null) {
			report_error("Enum deklaracija nije ispravna", enumAssignation_noNum);
		} else {
			Obj enumValueObj = new Obj(Obj.Con, enumAssignation_noNum.getI1(), Tab.intType);
			enumValueObj.setAdr(currentEnumValue++);
			for (Obj oneEnumSymbol : enumValues.symbols()){
				if (oneEnumSymbol.getAdr() == enumValueObj.getAdr()) {
					report_error("Vec postoji enum sa vrednoscu: " + enumValueObj.getAdr(), enumAssignation_noNum);
					return;
				}
			}
			if(!enumValues.insertKey(enumValueObj)) {
				report_error("Polje enuma je vec deklarisano!", enumAssignation_noNum);
			}

		}
		
	}
	
	@Override
	public void visit(EnumAssignation_num enumAssignation_num) {
		if (enumObj == null) {
			report_error("Enum deklaracija nije ispravna", enumAssignation_num);
		} else {
			Obj enumValueObj = new Obj(Obj.Con, enumAssignation_num.getI1(), Tab.intType);
			currentEnumValue = enumAssignation_num.getN2();
			enumValueObj.setAdr(currentEnumValue++);
			for (Obj oneEnumSymbol : enumValues.symbols()){
				if (oneEnumSymbol.getAdr() == enumValueObj.getAdr()) {
					report_error("Vec postoji enum sa vrednoscu " + enumValueObj.getAdr(), enumAssignation_num);
					return;
				}
			}
			if(!enumValues.insertKey(enumValueObj)) {
				report_error("Polje enuma je vec deklarisano!", enumAssignation_num);
			}

		}
	}
	
	@Override
	public void visit(FormPar_array formPar_array) {
		Obj varObj = null;
		if (currentMethod == null) {
			report_error("Semanticka greska", formPar_array);
		}
		else
			varObj = Tab.currentScope.findSymbol(formPar_array.getI2());
 
		if (varObj == null || varObj == Tab.noObj) {
			varObj = Tab.insert(Obj.Var, formPar_array.getI2(), new Struct(Struct.Array, currentType));
			if (currentMethod.getName().equals("main")) {
				report_error("Main ne sme da ima parametre(niz)!", formPar_array);
			}
			varObj.setFpPos(1);
			currentMethod.setLevel(currentMethod.getLevel() + 1);

		}
		else {
			report_error("Visestruka deinicija FormPar niza: " + formPar_array.getI2(), formPar_array);		
		}
	}

	/*=============================== DESIGNATOR...==================================*/
	@Override
	public void visit(FactorSub_char factorSub_char) {
		factorSub_char.struct = Tab.charType;
		
	}
	
	@Override
	public void visit(FactorSub_num factorSub_num) {
		factorSub_num.struct = Tab.intType;
		
	}
	
	@Override
	public void visit(FactorSub_bool factorSub_bool) {
		factorSub_bool.struct = boolType;
		
	}
	
	@Override
	public void visit(FactorSub_des factorSub_des) {
		if (factorSub_des.getDesignator() instanceof Designator_arLen) {
			factorSub_des.struct = Tab.intType;
		}
		else 
			factorSub_des.struct = factorSub_des.getDesignator().obj.getType();
		
	}
	
	@Override
	public void visit(FactorSub_newArr factorSub_newArr) {
		if (!factorSub_newArr.getExpr().struct.equals(Tab.intType)) {
			report_error("Vrednost indeksa nije int!", factorSub_newArr);
			factorSub_newArr.struct = Tab.noType;
		}
		else {
			factorSub_newArr.struct = new Struct(Struct.Array, currentType);
		}
	}

	@Override
	public void visit(FactorSub_expr factorSub_expr) {
		factorSub_expr.struct = factorSub_expr.getExpr().struct;
	}

	@Override
	public void visit(FactorSub_meth factorSub_meth) {
		if (factorSub_meth.getDesignator().obj.getKind() != Obj.Meth) {
			report_error("Neadekvatna metoda: " + factorSub_meth.getDesignator().obj.getName(), factorSub_meth);
			factorSub_meth.struct = Tab.noType;
		}
		else {
			factorSub_meth.struct = factorSub_meth.getDesignator().obj.getType();
			report_info("Pristupam funkciji: " + factorSub_meth.getDesignator().obj.getName(), factorSub_meth);
			List<Struct> formParList = new ArrayList<>();
			
			
			for(Obj o : factorSub_meth.getDesignator().obj.getLocalSymbols()) {
				if (o.getKind() == Obj.Var && o.getLevel() == 1 && (o.getFpPos() == 1 || factorSub_meth.getDesignator().obj.getName().equals("chr") || factorSub_meth.getDesignator().obj.getName().equals("ord") || factorSub_meth.getDesignator().obj.getName().equals("len"))) {
					formParList.add(o.getType());
				}
			}
			
			ActParTree actPars = new ActParTree();
			factorSub_meth.getActPars().traverseBottomUp(actPars);
			List<Struct> actParList = actPars.ActParsTop;
			if (formParList.size() != actParList.size()) {
				report_error("Razliciti broj parametara u metodi: " + factorSub_meth.getDesignator().obj.getName(), factorSub_meth);
				report_error("fp: " + formParList.size()+" ,ap: " + actParList.size(), factorSub_meth);
			}
			else {
				for (int i = 0; i < formParList.size(); i++) {
					Struct form = formParList.get(i);
					Struct act = actParList.get(i);
					if (!act.assignableTo(form)) {
						report_error("Greska u tipovima paremetara metode: " + factorSub_meth.getDesignator().obj.getName(), factorSub_meth);
					}
				}
			}

		}
		
	}
	
	@Override
	public void visit(Designator_var designator_var) { 
		Obj varId = Tab.find(designator_var.getI1());
		if (varId == Tab.noObj) {
			report_error("Ne postoji promenljiva " + designator_var.getI1(), designator_var);
			designator_var.obj = Tab.noObj;
		}
		else if (varId.getKind() != Obj.Var && varId.getKind() != Obj.Con && varId.getKind() != Obj.Meth) {
			report_error("Losa promenljiva u designatoru " + designator_var.getI1(), designator_var);
			designator_var.obj = Tab.noObj;
		}
		else {
			designator_var.obj = varId;
		}
		if (designator_var.obj.getKind() == Obj.Con) {
		       report_info("Pristup simbolickoj konstanti: " + designator_var.obj.getName(), designator_var);;
		   } else {
		       Obj temp = Tab.currentScope().findSymbol(designator_var.obj.getName());
			
		       if (temp != null) {
		           if (temp.getFpPos() == 1)
				       report_info("Pristup formalnom parametru: " + designator_var.obj.getName(), designator_var);
		           else
		        	   report_info("Pristup lokalnoj promenljivoj: " + designator_var.obj.getName(), designator_var);;
		       } 
		       else if (Tab.find(designator_var.obj.getName()) != Tab.noObj 
		                && designator_var.obj.getKind() != Obj.Meth) {
		    	   report_info("Pristup globalnoj promenljivoj: " + designator_var.obj.getName(), designator_var);;
		       }
		   }
	}
	
	@Override
	public void visit(DesignatorArrayName designatorArrayName) { //check
		Obj varArr = Tab.find(designatorArrayName.getI1());
		if (varArr == Tab.noObj) {
			report_error("Ne postoji promenljiva niza " + designatorArrayName.getI1(), designatorArrayName);
			designatorArrayName.obj = Tab.noObj;
		}
		else if (varArr.getKind() != Obj.Var || varArr.getType().getKind() != Struct.Array) {
		    report_error("Promenljiva nije niz: " + designatorArrayName.getI1(), designatorArrayName);
		    designatorArrayName.obj = Tab.noObj;
		}
		else {
			designatorArrayName.obj = varArr;
		}
	}
	
	@Override
	public void visit(DesignatorArrayLen designatorArrayLen) {
		Obj varArr = Tab.find(designatorArrayLen.getI1());
		if (varArr == Tab.noObj) {
			report_error("Ne postoji niz " + designatorArrayLen.getI1(), designatorArrayLen);
			designatorArrayLen.obj = Tab.noObj;
		}
		else if (varArr.getKind() != Obj.Var || varArr.getType().getKind() != Struct.Array) {
		    report_error("Promenljiva nije niz: " + designatorArrayLen.getI1(), designatorArrayLen);
		    designatorArrayLen.obj = Tab.noObj;
		}
		else {
			designatorArrayLen.obj = varArr;
		}
		
	}
	
	@Override
	public void visit(DesignatorEnumName den) {
	    Obj enumObjSearch = Tab.find(den.getI1());
	    if (enumObjSearch == Tab.noObj) {
	        report_error("Nepostojeci enum: " + den.getI1(), den);
	        den.obj = Tab.noObj;
	        return;
	    }

	    if (enumObjSearch.getKind() != Obj.Type || enumObjSearch.getType().getKind() != Struct.Enum) {
	        report_error("Ime nije enum: " + den.getI1(), den);
	        den.obj = Tab.noObj;
	        return;
	    }
	    
	    for (Obj o : enumObjSearch.getType().getMembers()){
			if (o.getName().equals(den.getI2())) {
				den.obj = o;
				return;
			}
		}
	    report_error("Enum " + den.getI1() + " nema polje " + den.getI2(), den);
	    den.obj = Tab.noObj;
	}


	
	@Override
	public void visit(Designator_arr designator_arr) {
		Obj arrObj = designator_arr.getDesignatorArrayName().obj;
		if (arrObj == Tab.noObj) {
			designator_arr.obj = Tab.noObj;
		}
		else if (!designator_arr.getExpr().struct.equals(Tab.intType)) {
			report_error("Vrednost indeksa nije int! " + designator_arr.getDesignatorArrayName().getI1(), designator_arr);
			designator_arr.obj = Tab.noObj;
		}
		else {
			designator_arr.obj = new Obj(Obj.Elem, arrObj.getName(),arrObj.getType().getElemType());
		}
		report_info("Pristupam elementu niza: " + designator_arr.obj.getName(), designator_arr);
	}
	
	@Override
	public void visit(Designator_arLen designator_arLen) {
		Obj arrObj = designator_arLen.getDesignatorArrayLen().obj;
		if (arrObj == Tab.noObj) {
			designator_arLen.obj = Tab.noObj;
		}
		else {
			designator_arLen.obj = arrObj;
		}
	}
	
	@Override
	public void visit(Designator_enum designator_enum) {
		Obj enObj = designator_enum.getDesignatorEnumName().obj;
		if (enObj == Tab.noObj) {
			designator_enum.obj = Tab.noObj;
		}
		else {
			designator_enum.obj = enObj;
		}
	}
	
	
	@Override
	public void visit(Factor factor) {
		if (factor.getUnary() instanceof Unary_minus) {
			if (factor.getFactorSub().struct.equals(Tab.intType)) {
				factor.struct = Tab.intType;
			}
			else {
				report_error("Negirana vrednost nije tipa int!",factor);
				factor.struct = Tab.noType;
			}
		}
		else {
			factor.struct = factor.getFactorSub().struct;
		}
		
	}

	/*================================EXPRESSIONS===============================*/
	
	@Override
	public void visit(MulopFactors_list mulopFactors_list) {
		mulopFactors_list.struct = mulopFactors_list.getFactor().struct;
	}

	@Override
	public void visit(MulopFactors_more mulopFactors_more) {
		Struct left= mulopFactors_more.getMulopFactors().struct;
		Struct right= mulopFactors_more.getFactor().struct;
		if (left.equals(Tab.intType) && right.equals(Tab.intType)) {
			mulopFactors_more.struct = Tab.intType;
		}
		else {
			report_error("Mulop operandi nisu tipa int!", mulopFactors_more);
			mulopFactors_more.struct = Tab.noType;
		}
	}
	
	@Override
	public void visit(Term term) {
		term.struct = term.getMulopFactors().struct;
	}
	
	@Override
	public void visit(AddopTerms_term addopTerms_term) {
		if (addopTerms_term.getTerm().struct.getKind() == Struct.Enum) {
			addopTerms_term.struct = new Struct(Struct.Int);
		}
		addopTerms_term.struct = addopTerms_term.getTerm().struct;
	}

	@Override
	public void visit(AddopTerms_add addopTerms_add) {
		Struct left= addopTerms_add.getAddopTerms().struct;
		Struct right= addopTerms_add.getTerm().struct;
		if (left.equals(Tab.intType) && right.equals(Tab.intType)) {
			addopTerms_add.struct = Tab.intType;
		}
		else {
			report_error("Addop operandi nisu tipa int!" +help(left.getKind()) + "-" + help(right.getKind()) , addopTerms_add);
			addopTerms_add.struct = Tab.noType;
		}
	}
	
	public String help(int a) {
		 
		if (a == Struct.Int) {
			return "INTEGER";
		}
		if (a == Struct.Enum) {
			return "ENUM";
		}
		else return "nesto drugo";
	}
	
	@Override
	public void visit(Expr_addop expr_addop) {
		expr_addop.struct = expr_addop.getAddopTerms().struct;
	}
	
	@Override
	public void visit(CondFacts_list condFacts_exp) {
		if (!condFacts_exp.getAddopTerms().struct.equals(boolType)) {
			report_error("CondFact nije tipa bool", condFacts_exp);
		}
		else {			
			condFacts_exp.struct = boolType;
		}
	}

	@Override
	public void visit(CondFacts_more condFacts_more) {
		Struct left = condFacts_more.getAddopTerms().struct;
		Struct right = condFacts_more.getAddopTerms1().struct;
		if (left.compatibleWith(right)) {
			if (left.isRefType() || right.isRefType()) {
				if (condFacts_more.getRelop() instanceof Relop_logEq || condFacts_more.getRelop() instanceof Relop_logNeq) {
					condFacts_more.struct = boolType;
				}
				else {
					report_error("CondFacts operandi su nizovi sa ilegalnim relop operacijama! ", condFacts_more);
					condFacts_more.struct = Tab.noType;
				}		
			}
			else {
				condFacts_more.struct = boolType;
			}
		}
		else {
			report_error("CondFacts operandi nisu boolType! ", condFacts_more);
			condFacts_more.struct = Tab.noType;
		}
	}
	
	@Override
	public void visit(CondFactsAND_list condFactsAND_list) {
		condFactsAND_list.struct = condFactsAND_list.getCondFacts().struct;
	}

	@Override
	public void visit(CondFactsAND_more condFactsAND_more) {
		Struct left= condFactsAND_more.getCondFactsAND().struct;
		Struct right= condFactsAND_more.getCondFacts().struct;
		if (left.equals(right)) {
			condFactsAND_more.struct = left;
		}
		else {
			report_error("CondFactsAND_more operandi nisu istog tipa!", condFactsAND_more);
			condFactsAND_more.struct = Tab.noType;
		}
	}

	

	@Override
	public void visit(CondTerm condTerm) {
		condTerm.struct = condTerm.getCondFactsAND().struct;
	}

	@Override
	public void visit(CondTermsOR_list condTermsOR_list) {
		condTermsOR_list.struct = condTermsOR_list.getCondTerm().struct;
	}

	@Override
	public void visit(CondTermsOR_more condTermsOR_more) {
		Struct left= condTermsOR_more.getCondTermsOR().struct;
		Struct right= condTermsOR_more.getCondTerm().struct;
		if (left.equals(boolType) && right.equals(boolType)) {
			condTermsOR_more.struct = boolType;
		}
		else {
			report_error("CondFactsAND_more operandi nisu istog tipa!", condTermsOR_more);
			condTermsOR_more.struct = Tab.noType;
		}
	}
	
	@Override
	public void visit(Condition condition) {
		condition.struct = condition.getCondTermsOR().struct;
		if (!condition.struct.equals(boolType)) {
			report_error("Condition nije tipa bool!", condition);
		}
	}

	@Override
	public void visit(Expr_condTerm expr_condTerm) {
	    
	    if (!expr_condTerm.getCondition().struct.equals(Tab.find("bool").getType())) {
	        report_error("Uslov u ? mora biti bool", expr_condTerm);
	        expr_condTerm.struct = Tab.noType;
	        return;
	    }

	   
	    Struct t1 = expr_condTerm.getExpr().struct;
	    Struct t2 = expr_condTerm.getExpr1().struct;

	    if (!t1.equals(t2)) {
	        report_error("Drugi i treći izraz u ? moraju biti istog tipa", expr_condTerm);
	        expr_condTerm.struct = Tab.noType;
	        return;
	    }

	    expr_condTerm.struct = t1;
	}

/*=======================================OSTALO=====================================*/

	@Override
	public void visit(DesignatorStatement_assign designatorStatement_assign) {
		int kind = designatorStatement_assign.getDesignator().obj.getKind();
		if (kind != Obj.Var && kind != Obj.Elem) {
			report_error("Neadekvatna promenljiva: "+ designatorStatement_assign.getDesignator().obj.getName(), designatorStatement_assign);	
		}
		else if (!designatorStatement_assign.getExpr().struct.assignableTo(designatorStatement_assign.getDesignator().obj.getType())) {
			report_error("Neadekvatna dodela: "+ designatorStatement_assign.getDesignator().obj.getType().getKind() + " " +
					designatorStatement_assign.getExpr().struct.getKind(), designatorStatement_assign);
			
			report_error("Neadekvatna dodela: "+ designatorStatement_assign.getDesignator().obj.getName(), designatorStatement_assign);	
		}
		
	}

	@Override
	public void visit(DesignatorStatement_inc designatorStatement_inc) {
		int kind = designatorStatement_inc.getDesignator().obj.getKind();
		if (kind != Obj.Var && kind != Obj.Elem) {
			report_error("Neadekvatna promenljiva INC: "+ designatorStatement_inc.getDesignator().obj.getName(), designatorStatement_inc);	
		}
		else if (!designatorStatement_inc.getDesignator().obj.getType().equals(Tab.intType)){
			report_error("Operand INC-a nije tipa int: "+ designatorStatement_inc.getDesignator().obj.getName(), designatorStatement_inc);	
		}
		
	}

	@Override
	public void visit(DesignatorStatement_dec designatorStatement_dec) {
		int kind = designatorStatement_dec.getDesignator().obj.getKind();
		if (kind != Obj.Var && kind != Obj.Elem) {
			report_error("Neadekvatna promenljiva INC: "+ designatorStatement_dec.getDesignator().obj.getName(), designatorStatement_dec);	
		}
		else if (!designatorStatement_dec.getDesignator().obj.getType().equals(Tab.intType)){
			report_error("Operand INC-a nije tipa int: "+ designatorStatement_dec.getDesignator().obj.getName(), designatorStatement_dec);	
		}
		
	}
	
	@Override
	public void visit(DesignatorStatement_meth designatorStatement_meth) {
		if (designatorStatement_meth.getDesignator().obj.getKind() != Obj.Meth) {
			report_error("Neadekvatna metoda: " + designatorStatement_meth.getDesignator().obj.getName(), designatorStatement_meth);
		}
		else {
			List<Struct> formParList = new ArrayList<>();
			for(Obj o : designatorStatement_meth.getDesignator().obj.getLocalSymbols()) {
				if (o.getKind() == Obj.Var && o.getLevel() == 1 && (o.getFpPos() == 1 || designatorStatement_meth.getDesignator().obj.getName().equals("chr") || 
						designatorStatement_meth.getDesignator().obj.getName().equals("ord") || designatorStatement_meth.getDesignator().obj.getName().equals("len"))) {
					formParList.add(o.getType());
				}
			}
			ActParTree actPars = new ActParTree();
			designatorStatement_meth.getActPars().traverseBottomUp(actPars);
			List<Struct> actParList = actPars.ActParsTop;
			if (formParList.size() != actParList.size()) {
				report_error("Razliciti broj parametara u metodi: " + designatorStatement_meth.getDesignator().obj.getName(), designatorStatement_meth);
			}
			else {
				for (int i = 0; i < formParList.size(); i++) {
					Struct form = formParList.get(i);
					Struct act = actParList.get(i);
					if (!act.assignableTo(form)) {
						report_error("Greska u tipovima paremetara metode: " + designatorStatement_meth.getDesignator().obj.getName(), designatorStatement_meth);
					}
				}
			}

		}
	}
	
	@Override
	public void visit(Statement_read statement_read) {
		int kind = statement_read.getDesignator().obj.getKind();
		Struct t = statement_read.getDesignator().obj.getType();
		if (kind != Obj.Var && kind != Obj.Elem) {
			report_error("Neadekvatna promenljiva za READ: "+ statement_read.getDesignator().obj.getName(), statement_read);	
		}
		else if (!t.equals(Tab.intType) && !t.equals(Tab.charType) && !t.equals(boolType)){
			report_error("Operand READ-a nije tipa int,char,bool: "+ statement_read.getDesignator().obj.getName(), statement_read);	
		}
		
	}
	
	@Override
	public void visit(Statement_print1 statement_print1) {
		Struct t = statement_print1.getExpr().struct;
		if (!t.equals(Tab.intType) && !t.equals(Tab.charType) && !t.equals(boolType)){
			report_error("Operand PRINTA-a nije tipa int,char,bool: ", statement_print1);	
		}
		
	}
	
	@Override
	public void visit(Statement_print2 statement_print2) {
		Struct t = statement_print2.getExpr().struct;
		if (!t.equals(Tab.intType) && !t.equals(Tab.charType) && !t.equals(boolType)){
			report_error("Operand PRINTA-a nije tipa int,char,bool: ", statement_print2);	
		}
		
	}
	
	@Override
	public void visit(Statement_ret1 statement_ret1) {
		retHappened = true;
		if (currentMethod.getType() != Tab.noType) {
			report_error("Nevalidan return u metodi " + currentMethod.getName(), statement_ret1);
		}
	}
	
	@Override
	public void visit(Statement_ret2 statement_ret2) {
		retHappened = true;
		if (!currentMethod.getType().equals(statement_ret2.getExpr().struct)) {
			report_error("Nevalidan return u metodi " + currentMethod.getName(), statement_ret2);
		}
	}

	@Override
	public void visit(ForNonTerm forNonTerm) {
		loopCnt++;
	}
	
	@Override
	public void visit(Statement_for statement_for) {
		loopCnt--;
	}
	
	@Override
	public void visit(Statement_break statement_break) {
		if (loopCnt == 0 && swCnt == 0) {
			report_error("Break nije u telu petlje ili switcha", statement_break);
		}
	}
	
	@Override
	public void visit(Statement_cont statement_cont) {
		if (loopCnt == 0) {
			report_error("Continue nije u telu petlje", statement_cont);
		}
	}
	
	
	@Override
	public void visit(Statement_switch statement_switch) {
		if (!statement_switch.getExpr().struct.equals(Tab.intType)) {
			report_error("Uslov switcha nije tipa int!", statement_switch);
		}
		SwitchBranches.clear();
		
	}
	
	@Override
	public void visit(CaseNonTerm caseNonTerm) {
		swCnt=1;
	}
	
	@Override
	public void visit(CaseNum caseNum) {
		if (SwitchBranches.contains(caseNum.getN1())) {
			report_error("Visestruka definicija iste switch grane!", caseNum);
		}
		else {
			SwitchBranches.add(caseNum.getN1());
		}
		swCnt--;
	}
	
}
	
	
	
