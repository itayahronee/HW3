package il.ac.tau.cs.software1.collections;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.HashMap;
import java.util.HashSet;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Collections;
public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Integer> result = new HashMap<>();
		Set<String> allStrings = new HashSet<>();
		Set<Character> allChars = new HashSet<>();
		int count = 0;
		for (Map<Character, Set<String>> map : mapsList) {
			for (Set<String> set : map.values()) {
				allStrings.addAll(set);
			}
			for (Character c : map.keySet()) {
				allChars.add(c);
			}
		}
		for (Character c : allChars) {
			result.put(c, 0);
		}
		for (String s : allStrings) {
			for (Character c : allChars) {
				count = countCharacterMappedToStrings(mapsList, c, s);
				if (count > result.getOrDefault(c, 0)) {
					result.put(c, count);
				}
			}
		}
		return result;
	}
	public static int countCharacterMappedToStrings(List<Map<Character, Set<String>>> mapsList, char c, String s) {
		int count = 0;
		for (Map<Character, Set<String>> map : mapsList) {
			if (map.containsKey(c)) {
				Set<String> set = map.get(c);
				if (set.contains(s)) {
					count++;
				}
			}
		}
		return count;
	}
		


	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> result = new ArrayList<>(lst);
		Comparator<Integer> comparator = (a,b) -> Double.compare(Math.cos(a % p), Math.cos(b % p));
		Collections.sort(result, comparator);
		return result;
	}
}
