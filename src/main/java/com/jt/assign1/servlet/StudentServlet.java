package com.jt.assign1.servlet;

import java.io.IOException;

import com.jt.assign1.dao.StudentDao;
import com.jt.assign1.model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/StudentServlet")
public class StudentServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private StudentDao studentDao;

    @Override
    public void init() {
        studentDao = new StudentDao();
    }

    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("Index.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

      
        request.setCharacterEncoding("UTF-8");

        Student st = new Student();

        st.setUserid(request.getParameter("userid"));
        st.setPassword(request.getParameter("password"));
        st.setName(request.getParameter("name"));
        st.setAddress(request.getParameter("address"));
        st.setCountry(request.getParameter("country"));
        st.setZip(request.getParameter("zip"));
        st.setEmail(request.getParameter("email"));
        st.setSex(request.getParameter("sex"));

     
        String[] languages = request.getParameterValues("language");
        if (languages != null) {
            st.setLanguage(String.join(", ", languages));
        } else {
            st.setLanguage("");
        }

        st.setAbout(request.getParameter("about"));

        try {
            studentDao.registerStudent(st);
        } catch (Exception e) {
            e.printStackTrace();
            throw new ServletException("Database error while registering student");
        }

        request.setAttribute("student", st);
        request.getRequestDispatcher("StudentInfo.jsp").forward(request, response);
    }
}
