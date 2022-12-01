package leidenuniv.symbolicai;

import java.util.*;
import logic.KB;
import logic.Predicate;
import logic.Sentence;
import logic.Term;


//public class MyAgent extends Agent {
//
//
//
//	@Override
//	public KB forwardChain(KB kb) {
//		//This method should perform a forward chaining on the kb given as argument, until no new facts are added to the KB.
//		//It starts with an empty list of facts. When ready, it returns a new KB of ground facts (bounded).
//		//The resulting KB includes all deduced predicates, actions, additions and deletions, and goals.
//		//These are then processed by processFacts() (which is already implemented for you)
//		//HINT: You should assume that forwardChain only allows *bound* predicates to be added to the facts list for now.
//
//
//		// nog niet goed
//		KB newKB = new KB();
//
//		// System.out.println("Starting KB: " + kb);
//
//		HashMap<String, Predicate> facts = new HashMap<>();
//		for(Sentence sentence:kb.rules()){
//			for(Predicate element:sentence.conclusions){
//				// System.out.println(element.bound());
//				if(element.bound()){
//					facts.put(element.toString(), element);
//				}
//			}
//		}
//		for(Sentence sentence:kb.rules()){
//			// System.out.println(sentence);
//			// System.out.println(facts);
//			HashMap<String, String> substitution = new HashMap<>();
//			Collection<HashMap<String, String>> collection = new HashSet<>();
//			boolean allSubs = findAllSubstitions(collection, substitution,sentence.conditions,facts);
//			for(HashMap<String,String> hashmap:collection){
//				for(Predicate conclusion:sentence.conclusions){
//					if(!conclusion.bound()){
//						Predicate substitutedPredicate = substitute(conclusion, hashmap);
//						Sentence newSentence = new Sentence(substitutedPredicate.toString());
//						newKB.add(newSentence);
//					}
//				}
//				// System.out.println(sentence);
//				// System.out.println(newKB.rules());
//			}
//		}
//		processFacts(newKB, kb ,null, kb, DEBUG);
//		// System.out.println("ikweethetniet: "+newKB);
//		return newKB;
//	}
//
//	@Override
//	public boolean findAllSubstitions(Collection<HashMap<String, String>> allSubstitutions,
//									  HashMap<String, String> substitution, Vector<Predicate> conditions, HashMap<String, Predicate> facts) {
//		//Recursive method to find *all* valid substitutions for a vector of conditions, given a set of facts
//		//The recursion is over Vector<Predicate> conditions (so this vector gets shorter and shorter, the farther you are with finding substitutions)
//		//It returns true if at least one substitution is found (can be the empty substitution, if nothing needs to be substituted to unify the conditions with the facts)
//		//allSubstitutions is a list of all substitutions that are found, which was passed by reference (so you use it build the list of substitutions)
//		//substitution is the one we are currently building recursively.
//		//conditions is the list of conditions you  still need to find a subst for (this list shrinks the further you get in the recursion).
//		//facts is the list of predicates you need to match against (find substitutions so that a predicate form the conditions unifies with a fact)
//
//
//		// wellich goed
//		if(!conditions.isEmpty()){
//			for(Predicate unifiedValue:facts.values()){
//				Vector<Predicate> newConditions = new Vector<>(conditions);
//				HashMap<String, String> newHashmap = new HashMap<>(substitution);
//				HashMap<String, String> unifiedMap = new HashMap<>();
//
//				if(newConditions.get(0).eql){
//					Predicate result = substitute(newConditions.get(0), newHashmap);
//					if(!result.eql()){
//						continue;
//					}
//				} else if(newConditions.get(0).not){
//					Predicate result = substitute(newConditions.get(0), newHashmap);
//					if(!result.not()){
//						continue;
//					}
//				}
//				else{
//					//Result by substitute with given substitutions
//					Predicate result = substitute(newConditions.get(0), newHashmap);
//					unifiedMap= unifiesWith(result, unifiedValue);
//				}
//				if(unifiedMap!=null){
//					newConditions.remove(0);
//					newHashmap.putAll(unifiedMap);
//					findAllSubstitions(allSubstitutions, newHashmap, newConditions, facts);
//				}
//			}
//		} else{
//			allSubstitutions.add(substitution);
//			System.out.println(allSubstitutions);
//			return !allSubstitutions.isEmpty();
//		}
//		return !allSubstitutions.isEmpty();
//	}
//
//	@Override
//	public HashMap<String, String> unifiesWith(Predicate p, Predicate f) {
//		//Returns the valid substitution for which p predicate unifies with f
//		//You may assume that Predicate f is fully bound (i.e., it has no variables anymore)
//		//The result can be an empty substitution, if no subst is needed to unify p with f (e.g., if p an f contain the same constants or do not have any terms)
//		//Please note because f is bound and p potentially contains the variables, unifiesWith is NOT symmetrical
//		//So: unifiesWith("human(X)","human(joost)") returns X=joost, while unifiesWith("human(joost)","human(X)") returns null
//		//If no subst is found it returns null
//
//
//		// vmg goed
//		HashMap<String, String> map = new HashMap<>();
//		int i = 0;
//		if(p.getName().equals(f.getName())&&p.getTerms().size()==f.getTerms().size()){
//			for(Term pterm:p.getTerms()){
//				Term fterm = f.getTerm(i);
//				if(!pterm.var && (!pterm.toString().equals(fterm.toString()))){
//					return null;
//				} if(!pterm.toString().equals(fterm.toString())){
//					if (pterm.toString().length() == 1) {
//						map.put(pterm.toString(), fterm.toString());
//					}
//				}
//				i++;
//			}return map;
//		} else{
//			return null;
//		}
//	}
//
//	@Override
//	public Predicate substitute(Predicate old, HashMap<String, String> s) {
//		// Substitutes all variable terms in predicate <old> for values in substitution <s>
//		//(only if a key is present in s matching the variable name of course)
//		//Use Term.substitute(s)
//
//		//NOTE: sws goed
//		Predicate newPredicate = new Predicate(old.toString());
//		boolean hasTerms =newPredicate.hasTerms();
//
//		if(s==null){return null;}
//
//		if(hasTerms){
//			for(Term term:newPredicate.getTerms()){
//				term.substitute(s);
//			}
//		}
//		return newPredicate;
//	}
//
//	@Override
//	public Plan idSearch(int maxDepth, KB kb, Predicate goal) {
//		//The main iterative deepening loop
//		//Returns a plan, when the depthFirst call returns a plan for depth d.
//		//Ends at maxDepth
//		//Predicate goal is the goal predicate to find a plan for.
//		//Return null if no plan is found.
//		return null;
//	}
//
//	@Override
//	public Plan depthFirst(int maxDepth, int depth, KB state, Predicate goal, Plan partialPlan) {
//		//Performs a depthFirst search for a plan to get to Predicate goal
//		//Is a recursive function, with each call a deeper action in the plan, building up the partialPlan
//		//Caps when maxDepth=depth
//		//Returns (bubbles back through recursion) the plan when the state entails the goal predicate
//		//Returns null if capped or if there are no (more) actions to perform in one node (state)
//		//HINT: make use of think() and act() using the local state for the node in the search you are in.
//		return null;
//	}
//}

public class MyAgent extends Agent {



	@Override
	public KB forwardChain(KB kb) {
		//This method should perform a forward chaining on the kb given as argument, until no new facts are added to the KB.
		//It starts with an empty list of facts. When ready, it returns a new KB of ground facts (bounded).
		//The resulting KB includes all deduced predicates, actions, additions and deletions, and goals.
		//These are then processed by processFacts() (which is already implemented for you)
		//HINT: You should assume that forwardChain only allows *bound* predicates to be added to the facts list for now.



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
				boolean foundSubstitution = findAllSubstitions(collection, substitutions, conditions, factslist);
				if(foundSubstitution){
					for(HashMap<String, String> sub: collection){ // for each substitution
						for(Predicate conclusion: sent.conclusions){
							Predicate substitution = substitute(conclusion, sub);
							if(!factslist.containsKey(substitution.toString()) && !preds.contains(substitution)) {
								preds.add(substitution);// add the inferred conclusion to our collection of preds .
								factslist.put(substitution.toString(), substitution);
							}
						}
					}
				}
			}
		}
		return  new KB(preds);
	}

	@Override
	public boolean findAllSubstitions (Collection <HashMap<String,String>>allSubstitutions,HashMap<String,String>substitution,Vector<Predicate>
												conditions,HashMap<String,Predicate>facts){

		if (conditions.size () == 0) { 
			// all conditions met , so we haveasubtitition .
			 allSubstitutions.add(substitution);
			 return true ;
			 }
		
		 Predicate temp = conditions.remove (0) ; // take one condition
		
		 // fill in the known values for the variables of the take condition .
		 Predicate temp2 = substitute (temp , substitution );
		
		 if (temp2.neg) {
			 if (temp2.bound ()) {
				
				 // set negation to false , which allows us to use the toString for the hashmap .
				 temp2.neg = false ;
				 if (facts.get (temp2.toString ()) != null) {
					 // the negated predicate is found as a fact thus the negation is false .
					
					 conditions.add(0,temp);
					 // add back to the conditions list when bubbling up.
					 return false ;
					 }
				
				// not found as fact , thus continue checking the other conditions.
				findAllSubstitions(allSubstitutions,substitution,conditions,facts);
				conditions.add (0,temp ); // add back to the conditions list when bubbling up.
				return true ;
								}
						// temp2 is not fully bounded .
			for (Predicate fact : facts.values ()) {
				HashMap < String,String > myList = unifiesWith (temp2,fact );
				if (myList == null) { // we can not substitute,thus the negated predicate is true .
					continue ;
					}// if we found a list for our (partially bounded) predicate temp2 it means that
				// we found a substitution for which this predicate is true ( and thus the negation is false )
				// and so all conditions can not be true .
				conditions.add(0,temp ); // add back to the conditions list when bubbling up.
				return false ;
				}
						// We could not verify that our predicate is true,thus the negation holds for
			// all facts known .
			findAllSubstitions(allSubstitutions,substitution,conditions,facts);
			conditions.add (0,temp ); // add back to the conditions list when bubbling up.
			return true;
			}
				// predicate !=(X,Y)
		if (temp2.not) { // if condition is X != Y
			if (temp2.not ()) { // after substitution the not equal holds for the known constants .
				findAllSubstitions(allSubstitutions,substitution,conditions,facts);
				conditions.add (0,temp ); // add back to the conditions list when bubbling up.
				return true ;
				} else {
				conditions.add (0,temp ); // add back to the conditions list when bubbling up.
				return false ;
						}
			}
				// predicate =(X,Y)
		if (temp2.eql) { // if condition is X == Y
			if (temp2.eql ()) {
				// after substitution the equals holds for the known constants .
				findAllSubstitions (allSubstitutions,substitution,conditions,facts );
				conditions.add(0,temp );
				// add back to the conditions list when bubbling up.
				return true ;
				} else {
				conditions.add (0,temp );
				// add back to the conditions list when bubbling up.
				return false ;
				}
			}
				// we fully bounded temp2 with our substitution,thus this should be a fact in
		// our
		// fact KB.
		if (temp2.bound ()) {
			if (facts.get (temp2.toString ()) == null) { // if not in fact	KB return false ;
				conditions.add (0,temp ); // add back to the conditions list	when bubbling up.
				return false ;
				}
			// in fact KB,thus we can continue .
			findAllSubstitions (allSubstitutions,substitution,conditions
					, facts );
			conditions.add (0,temp ); // add back to the conditions list when bubbling up.
			return true ;
			}
		for (Predicate fact : facts.values ()) {
			HashMap < String,String > result = unifiesWith (temp2,fact ); // try to make temp2 fully bounded .
			if (result != null) { // unification is possible
				result.putAll (substitution ); // Add the given substitution list to the newly created list
				findAllSubstitions (allSubstitutions,result,conditions ,
						facts);
				}
			}
		conditions.add (0,temp ); 
		 // add back to the conditions list when bubbling up.
		return allSubstitutions.size () > 0;
		}


	@Override
	public HashMap<String, String> unifiesWith(Predicate p, Predicate f) { // Done
		//Returns the valid substitution for which p predicate unifies with f
		//You may assume that Predicate f is fully bound (i.e., it has no variables anymore)
		//The result can be an empty substitution, if no subst is needed to unify p with f (e.g., if p an f contain the same constants or do not have any terms)
		//Please note because f is bound and p potentially contains the variables, unifiesWith is NOT symmetrical
		//So: unifiesWith("human(X)","human(joost)") returns X=joost, while unifiesWith("human(joost)","human(X)") returns null
		//If no subst is found it returns null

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

		int i = 0;
		int j = 0;

		// Handling of negation
		if(p.neg && Objects.equals(p.getName(), f.getName())){
			for(Term pT: pTerms){
				if(Objects.equals(pT.toString(), fTerms.get(j).toString())){
					return null;
				} else {
					j++;
				}
			}
			return results;
		} else if(p.neg){
			return results;
		}

		// Normal unifies with without negation handling.
		if(Objects.equals(p.getName(), f.getName())) {
			for(Term pT: pTerms){
				if(!pT.var && (!Objects.equals(pT.toString(), fTerms.get(i).toString()))){
					return null;
				} if(!Objects.equals(pT.toString(), fTerms.get(i).toString())) {
					results.put(pT.toString(), fTerms.get(i).toString());
				}
				i++;
			}
			return results;
		} else { return null; }
	}

	@Override
	public Predicate substitute(Predicate old, HashMap<String, String> s) { // Done
		// Substitutes all variable terms in predicate <old> for values in substitution <s>
		//(only if a key is present in s matching the variable name of course)
		//Use Term.substitute(s)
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
		//The main iterative deepening loop
		//Returns a plan, when the depthFirst call returns a plan for depth d.
		//Ends at maxDepth
		//Predicate goal is the goal predicate to find a plan for.
		//Return null if no plan is found.
		return null;
	}

	@Override
	public Plan depthFirst(int maxDepth, int depth, KB state, Predicate goal, Plan partialPlan) {
		//Performs a depthFirst search for a plan to get to Predicate goal
		//Is a recursive function, with each call a deeper action in the plan, building up the partialPlan
		//Caps when maxDepth=depth
		//Returns (bubbles back through recursion) the plan when the state entails the goal predicate
		//Returns null if capped or if there are no (more) actions to perform in one node (state)
		//HINT: make use of think() and act() using the local state for the node in the search you are in.
		return null;
	}
}