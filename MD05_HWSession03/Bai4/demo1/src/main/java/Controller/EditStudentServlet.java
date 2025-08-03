package Controller;

import Model.Student;
import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = "/editStudent.jsp")
public class EditStudentServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int index = Integer.parseInt(request.getParameter("index"));
        List<Student> students = StudentListServlet.getStudents();
        Student student = students.get(index);

        request.setAttribute("student", student);
        request.setAttribute("index", index);
        request.getRequestDispatcher("editStudent.jsp").forward(request, response);
    }
}
