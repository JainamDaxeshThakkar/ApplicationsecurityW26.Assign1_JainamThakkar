package com.jt.assign1.servlet;

import java.io.IOException;
import com.jt.assign1.model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/StudentServlet")
public class StudentServlet extends HttpServlet {
	

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Student st = new Student();

        st.setUserid(request.getParameter("userid"));
        st.setPassword(request.getParameter("password"));
        st.setName(request.getParameter("name"));
        st.setAddress(request.getParameter("address"));
        st.setCountry(request.getParameter("country"));
        st.setZip(request.getParameter("zip"));
        st.setEmail(request.getParameter("email"));
        st.setSex(request.getParameter("sex"));
        st.setLanguage(request.getParameter("language"));
        st.setAbout(request.getParameter("about"));

        request.setAttribute("student", st);
        request.getRequestDispatcher("StudentInfo.jsp").forward(request, response);
    }
}
