package il.ac.tau.cs.software1.collections;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		int count = mapsList.size();
		Map<Character, Integer> result = new HashMap<>();
		Map<Character, Map<String, Integer>> countsByChar = new HashMap<>();
		for (int i =0; i < count; i++){
			Map<Character, Set<String>> map = mapsList.get(i);
			for (Character key : map.keySet()) {
				Set<String> list = map.get(key);
				int length = list.size();
				Map<String, Integer> valueCounts = new HashMap<>();
				if (countsByChar.get(key)!= null){
					valueCounts = countsByChar.get(key);}
				for(String s : list){
					valueCounts.put(s, valueCounts.getOrDefault(s, 0) + 1);
				}
				countsByChar.put(key, valueCounts);
			}
		}
		for (Character key : countsByChar.keySet()){
			int max_num = 0;
			for(int num: countsByChar.get(key).values()){
				max_num = Math.max(max_num, num);
			}
			result.put(key, max_num);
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
