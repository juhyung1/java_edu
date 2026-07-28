package map;

import java.util.LinkedHashMap;
import java.util.Map;

// Map : 순서 유지, 중복 O( 값에 대해서만 )
public class Map02_LinkedHaspMap {
	public static void main(String[] args) {
		// Key- Value 쌍으로 이루어져 있다.
		
		Map<String, String> map = new LinkedHashMap<>();
		
		map.put("양띵균", "Java");
		map.put("고경민", "Java");
		map.put("진유진", "한국어");
		map.put("양예서", null);
		map.put("양명균", null);
		map.put(null, null); // null 키 하나 허용
		map.put("양띵균", "python");
		
		
		System.out.println(map);
		
		System.out.println(map.keySet());
		System.out.println(map.get("양예서이"));
		
		for(String key : map.keySet()) {
			System.out.println(map.get(key));
		}
		
		
	}

}
