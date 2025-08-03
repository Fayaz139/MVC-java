

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class PercentageController extends HttpServlet {

	

	public void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		HttpSession session = request.getSession();
		PrintWriter pw = response.getWriter();
		int m1 = (int) session.getAttribute("marks1");
		int m2 = (int) session.getAttribute("marks2");
		int m3 = (int) session.getAttribute("marks3");
		float percentage = calculatePercentage(m1,m2,m3);
		pw.println("Percentage: " +percentage);

	}

	public float calculatePercentage(int m1, int m2, int m3) {
		return ((float)(m1+m2+m3)/300)*100;
	}

}
