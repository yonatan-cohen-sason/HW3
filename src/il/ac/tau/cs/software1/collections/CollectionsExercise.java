package il.ac.tau.cs.software1.collections;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.HashMap;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String, Integer>> counts = new HashMap<>();

		for (Map<Character, Set<String>> dict : mapsList) {
			for (Character c:dict.keySet()) {
				if (!counts.containsKey(c)) {
					counts.put(c, new HashMap<>());
				}
				Map<String, Integer> counts_c = counts.get(c);
				for (String s : dict.get(c)) {
					counts_c.put(s, counts_c.getOrDefault(s, 0) + 1);
				}
			}
		}
		Map<Character, Integer> result = new HashMap<>();
		for (Character c:counts.keySet()) {
			int max = 0;
			for (int count: counts.get(c).values()) {
				if (count > max) {
					max = count;
				}
			}
			result.put(c, max);
		}
		return result;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		// TODO: implement
		return null;
	}
}
