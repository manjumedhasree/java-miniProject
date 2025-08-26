package com.gqt;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
public class SaveRecord extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		Students s1= new Students();
		String sidStr = request.getParameter("sid");
		String amountStr = request.getParameter("amount");

		if (sidStr != null && amountStr != null) {
			int sid1 = Integer.parseInt(sidStr);
			float amount1 = Float.parseFloat(amountStr);

			String name = request.getParameter("fn");
			String gender = request.getParameter("gender");
			String city = request.getParameter("city");
			String course = request.getParameter("course");

			s1.setSid(sid1);
			s1.setName(name != null ? name.trim() : "");
			s1.setGender(gender != null ? gender.trim() : "");
			s1.setCity(city != null ? city.trim() : "");
			s1.setCourse(course != null ? course.trim() : "");
			s1.setAmount(amount1);

			SessionFactory sf = new Configuration().configure().buildSessionFactory();
			Session session = sf.openSession();
			session.beginTransaction();
			session.save(s1);
			session.getTransaction().commit();
			session.close();

			response.sendRedirect("/01-Mini-Project/save.jsp");
		} else {
			response.getWriter().println("Missing required parameters: sid or amount");
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
