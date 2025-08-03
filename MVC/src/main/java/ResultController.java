

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class ResultController extends HttpServlet {
	
	GetData ref;
	PrintWriter pw = null;
	HttpSession session = null;
	
	public void init() {
		try {
			ref = new GetData();
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}

	public void service(HttpServletRequest request, HttpServletResponse response) {
		
		try {
			String uidata = request.getParameter("id");
			ref.getStudent(Integer.parseInt(uidata));
			int id = ref.getId();
			String name = ref.getName();
			int m1 = ref.getMarks1();
			int m2 = ref.getMarks2();
			int m3 = ref.getMarks3();
			
			session = request.getSession(true);
			session.setAttribute("marks1", m1);
			session.setAttribute("marks2", m2);
			session.setAttribute("marks3", m3);
			
			pw = response.getWriter();
			pw.println("<!DOCTYPE html>");
			pw.println("<HTML>");
			pw.println("<HEAD>");
			pw.println("<TITLE>YOUR RESULT</TITLE> </head>");
			pw.println("<BODY>");
			pw.println("<TABLE BORDER>");
			pw.println("<tr><th>ID</th><th>NAME</th><th>MARKS-1</th><th>MARKS-2</th><th>MARKS-3</th></tr>");
			pw.println("<tr><td>"+id+"</td><td>"+name+"</td><td>"+m1+"</td><td>"+m2+"</td><td>"+m3+"</td>");
			pw.println("</table>");
			
			request.getServletContext().getRequestDispatcher("/PercentageController").include(request, response);
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public void destroy() {
		try {
			ref = null;
			pw.close();
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
}
