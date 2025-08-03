package Controller;

import Model.Student;
import Model.UserLogin;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/studentList")
public class StudentListServlet extends HttpServlet {
    private static List<Student> students = new ArrayList<>();

    static {
        students.add(new Student("An", 20, "Hà Nội"));
        students.add(new Student("Bình", 22, "Hồ Chí Minh"));
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (!UserLogin.isLogin()) {
            response.sendRedirect("login.jsp");
            return;
        }

        request.setAttribute("students", students);
        RequestDispatcher dispatcher = request.getRequestDispatcher("studentList.jsp");
        dispatcher.forward(request, response);
    }
}
