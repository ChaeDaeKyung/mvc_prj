package day0724.useinheritance;

import java.util.HashMap;
import java.util.Map;

public class Test {
	public static void main(String[] args) {
		//상속을 사용하지 않았을때 => 값을 꺼내서 사용할 때 중복코드가 많이 발생.
		//1. Map 생성
		Map<String, TestParent> map = new HashMap<String, TestParent>();
		//2. 값할당
		map.put("M001",	 new TestA());
		map.put("M002",	 new TestB());
		map.put("M003",	 new TestC());
		//3. 값얻기 ( 에러가 발생하므로 key를 비교하여 Casting을 다르게 하는 코드
		String key = "M003";
		if(map.containsKey(key)) {
			TestParent tp = map.get(key);
			//객체 다형성
			System.out.println(tp.execute());
		}// end if
		
	}
}
