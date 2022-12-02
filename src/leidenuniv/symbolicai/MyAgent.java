package leidenuniv.symbolicai;

import java.util.*;
import logic.KB;
import logic.Predicate;
import logic.Sentence;
import logic.Term;

public class MyAgent extends Agent {



	@Override
	public KB forwardChain(KB kb) {
		HashMap<String, Predicate> factslist = new HashMap<String, Predicate>();
		Collection<Predicate> preds = new Vector<Predicate>();
		for(Sentence sent: kb.rules()) {
			for(Predicate p: sent.conclusions) {
				if(p.bound() && !preds.contains(p) && sent.conditions.size() == 0) {
					preds.add(p);
					factslist.put(p.toString(),p);
				}
			}
		}

		// logic actual forwardChaining.
		while(!preds.isEmpty()){
			for(Sentence sent: kb.rules()){
				Vector<Predicate> conditions = new Vector<>(sent.conditions);
				Collection<HashMap<String, String>> collection = new HashSet<>();
				HashMap<String, String> substitutions = new HashMap<>();
				boolean goodsubsitutions = findAllSubstitions(collection, substitutions, conditions, factslist);
				if(goodsubsitutions){
					for(HashMap<String, String> sub: collection){ // for each substitution
						for(Predicate c: sent.conclusions){
							Predicate sub2 = substitute(c, sub);
							String sub2string = sub2.toString();
							if(!factslist.containsKey(sub2string) && !preds.contains(sub2)) {
								factslist.put(sub2string, sub2);
								preds.add(sub2);// add conclusion

							}
						}
					}
				}
			}
		}
		return  new KB(preds);
	}

	@Override
	public boolean findAllSubstitions(Collection <HashMap<String,String>>allSubstitutions,HashMap<String,String>substitution,Vector<Predicate>
												conditions,HashMap<String,Predicate>facts){

		if(conditions.isEmpty()){
			allSubstitutions.add(substitution);
			return !allSubstitutions.isEmpty();
		}
		
		 Predicate condition = conditions.get(0);
		
		 // fill in the known substitutions.
		 Predicate result = substitute (condition,substitution);
		
		 if (result.neg) {
			 if (result.bound ()) {
				 result.neg = false ;
				 if (facts.get (result.toString ()) != null) {
					 return false ;
					 }
				

				findAllSubstitions(allSubstitutions,substitution,conditions,facts);
				return true ;
								}
			 // result should not be bounded.
			for (Predicate fact : facts.values ()) {
				HashMap < String,String > myList = unifiesWith (result,fact );
				if (myList != null) { // we can not substitute,thus the negated predicate is true .
					findAllSubstitions(allSubstitutions,substitution,conditions,facts);
					}
				}

			return true;
			}

		 // predicate =(X,Y)
		 else if (result.eql) { // if condition is X == Y
			 if (result.eql()) {
				 // after substitution the equals holds for the known constants .
				 findAllSubstitions(allSubstitutions, substitution, conditions, facts);
			 }
		 }
				// predicate !=(X,Y)
		else if (result.not) { // if condition is X != Y
			 if (result.not()) {
				 findAllSubstitions(allSubstitutions, substitution, conditions, facts);
			 }
		 }


		if (result.bound ()) {
			if (facts.get (result.toString ()) == null) { // if not in fact	KB return false ;
				return false ;
				}
			//fact  in KB .
			findAllSubstitions (allSubstitutions,substitution,conditions,facts);
			return true ;
			}
		for (Predicate fact : facts.values ()) {
			HashMap<String,String> resultFullyBounded = unifiesWith (result,fact ); // try to make result fully bounded .
			if (resultFullyBounded != null) { // unification is possible
				resultFullyBounded.putAll (substitution ); // Add the given substitution list to the newly created list
				findAllSubstitions(allSubstitutions,resultFullyBounded,conditions ,
						facts);
				}
			}
		return allSubstitutions.size () > 0;
		}


	@Override
	public HashMap<String, String> unifiesWith(Predicate p, Predicate f) { // Done
		HashMap<String, String> results = new HashMap<>();
		Vector<Term> pTerms = p.getTerms();
		Vector<Term> fTerms = f.getTerms();

		if(Objects.equals(p.getName(), f.getName())) {
			Vector<Term> pset = p.getTerms();
			Vector<Term> fset = f.getTerms();
			if(pset.size() != fset.size()) {
				return null;
			}
		}

		int index = 0;
		int index2 = 0;

		// Handling of negation
		if(p.neg && Objects.equals(p.getName(), f.getName())){
			for(Term pT: pTerms){
				if(Objects.equals(pT.toString(), fTerms.get(index2).toString())){
					return null;
				} else {
					index2++;
				}
			}
			return results;
		} else if(p.neg){
			return results;
		}

		// Normal unifies with without negation handling.
		if(Objects.equals(p.getName(), f.getName())) {
			for(Term pT: pTerms){
				if(!pT.var && (!Objects.equals(pT.toString(), fTerms.get(index).toString()))){
					return null;
				} if(!Objects.equals(pT.toString(), fTerms.get(index).toString())) {
					results.put(pT.toString(), fTerms.get(index).toString());
				}
				index++;
			}
			return results;
		} else { return null; }
	}

	@Override
	public Predicate substitute(Predicate old, HashMap<String, String> s) { // Done
		Predicate term = new Predicate (old.toString());
		if(s == null) { return null; }

		boolean hasTerms = term.hasTerms();
		if(hasTerms){
			for (int x = 0; x < term.getTerms().size();x++) {
				term.getTerm(x).substitute(s);
				 }
		}

		return term;
	}

	@Override
	public Plan idSearch(int maxDepth, KB kb, Predicate goal) {
		for(int i = 0; i < maxDepth; i++){
			Plan plan = depthFirst(i, 0 , kb, goal, new Plan());
			if(plan != null && plan.size() > 0){
				return plan;
			}
		}
		return null;
	}

	@Override
	public Plan depthFirst(int maxDepth, int depth, KB state, Predicate goal, Plan partialPlan) {
		if (depth == maxDepth) {
			return null;
		}

		KB knowledgeBase = new KB();
		KB localState = new KB();
		think(localState, null, knowledgeBase);
		for (Sentence sentence : state.rules()) {
			localState.add(sentence);
		}
		if (localState.contains(goal)) {
			return new Plan();
		}


		for (Sentence sentence : localState.rules()) {
			act(null, new Predicate(sentence), localState, null);
			partialPlan.add(sentence);
		}
		if (depthFirst(maxDepth, depth + 1, localState, goal, partialPlan) != null) {
			return partialPlan;
		} else {
			localState = new KB();
			for (Sentence sentence : state.rules()) {
				localState.add(sentence);
			}
			partialPlan.removeElementAt(partialPlan.size() - 1);
		}




		// no plan found
		return null;
	}
}