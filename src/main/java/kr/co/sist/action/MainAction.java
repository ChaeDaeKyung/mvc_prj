package kr.co.sist.action;

import java.io.IOException;
import java.rmi.ServerException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class MainAction implements Action {

	private String url;
	private boolean forwardFlag;
	
	@Override
	public void execute(HttpServletRequest request, HttpServletResponse response) throws ServerException, IOException {
		url = "index.jsp";
		
		List<String> list = new ArrayList<String>();
		list.add("자바");
		list.add("오라클");
		list.add("JDBC");
		list.add("HTML");
		//scope 객체를 사용하여 service객체에서 업무 처리한 결과를 저장한다.
		//page, request, session, application
		request.setAttribute("data", list);
		
		String name = request.getParameter("name");
		//web parameter의 휴효성 검증
		System.out.println("파라미터 이름 : " + name);
		//관계유지 객체의 사용.
		HttpSession session = request.getSession();
		Cookie[] cookies = request.getCookies();
		
		System.out.println(session);
		System.out.println(cookies);
		
		forwardFlag = true;
	}

	@Override
	public String moveURL() {
		return url;
	}

	@Override
	public boolean isForward() {
		return forwardFlag;
	}

}
