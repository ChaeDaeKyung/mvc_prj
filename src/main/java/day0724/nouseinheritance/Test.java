package day0724.nouseinheritance;

import java.util.HashMap;
import java.util.Map;

public class Test {
	public static void main(String[] args) {
		//상속을 사용하지 않았을때 => 값을 꺼내서 사용할 때 중복코드가 많이 발생.
		//1. Map 생성
		Map<String, Object> map = new HashMap<String, Object>();
		//2. 값할당
		map.put("M001",	 new TestA());
		map.put("M002",	 new TestB());
		map.put("M003",	 new TestC());
		//3. 값얻기 ( 에러가 발생하므로 key를 비교하여 Casting을 다르게 하는 코드
		String key = "M003";
		if(map.containsKey(key)) {
			if("M001".equals(key)) {
				TestA ta = (TestA) map.get(key);
				System.out.println(ta.excute());
			}// end if
			if("M002".equals(key)) {
				TestB tb = (TestB) map.get(key);
				System.out.println(tb.excute());
			}// end if
			if("M003".equals(key)) {
				TestC tc = (TestC) map.get(key);
				System.out.println(tc.excute());
			}// end if
		}// end if
		
	}
}
