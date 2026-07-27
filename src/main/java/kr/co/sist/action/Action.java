package kr.co.sist.action;

import java.io.IOException;
import java.rmi.ServerException;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public interface Action {
	/**
	 * web parameter 처리, 관계유지 객체
	 * @param request
	 * @param response
	 * @throws ServerException
	 * @throws IOException
	 */
	public void execute(HttpServletRequest request, HttpServletResponse response) throws ServerException, IOException;
	
	/**
	 * Main Controller에서 이동할 페이지의 URL을 사용하기위해서 정의
	 * @return
	 */
	public String moveURL();
	
	/**
	 * Main Controller에서 이동할 view 페이지로 이동할 방식을 설정 (forward, redirect)
	 * @return
	 */
	public boolean isForward();
	
}
