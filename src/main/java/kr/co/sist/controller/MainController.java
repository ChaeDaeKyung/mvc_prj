package kr.co.sist.controller;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import kr.co.sist.action.Action;
import kr.co.sist.action.BoardListAction;
import kr.co.sist.action.LoginAction;
import kr.co.sist.action.MainAction;

public class MainController extends HttpServlet {
	private static Map<String, Action> siteMap = new HashMap<String, Action>();
	static {
		//main화면
		siteMap.put("M001", new MainAction());
		//게시판 리스트
		siteMap.put("B001", new BoardListAction());
		//로그인폼
		siteMap.put("L001", new LoginAction());
	}// static영역
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//System.out.println("GET!!");
		doPost(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//System.out.println("POST!!!");
		//요청에 대한 전처리 훅
		request.setCharacterEncoding("UTF-8");
		
		String cmd = request.getParameter("cmd");
		if(cmd == null) {
			//parameter가 존재하지 않으면 MainAction으로 설정
			cmd = "M001";
		}// end if
		if(!siteMap.containsKey(cmd)) {
			//입력된 키가 훼손되거나 문제가 생겻을시 MainAction으로 설정
			cmd = "M001";
		}// end if
		
		Action action = siteMap.get(cmd);
		action.execute(request, response);
		String url = action.moveURL();
		boolean forwardFlag = action.isForward();
		
		moveURL(request, response, url, forwardFlag);
	}
	
	private void moveURL(HttpServletRequest request, HttpServletResponse response, String url, boolean forwardFlag) throws ServletException, IOException  {
		if(forwardFlag) {
			System.out.println("forward : " + url);
			RequestDispatcher rd = request.getRequestDispatcher("index.jsp");
			rd.forward(request, response);
		} else {
			System.out.println("redirect : " + url);
			response.sendRedirect(url);
		}
	}

}
