package Controller;
import Model.Student;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = "/studentList.jsp")
public class StudentListServlet extends HttpServlet {
    private static List<Student> students = new ArrayList<>();

    static {
        students.add(new Student("An", 20, "Hà Nội"));
        students.add(new Student("Bình", 22, "Hồ Chí Minh"));
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("students", students);
        RequestDispatcher dispatcher = request.getRequestDispatcher("studentList.jsp");
        dispatcher.forward(request, response);
    }

    public static List<Student> getStudents() {
        return students;
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String servletPath = req.getServletPath();

        if ("/delete".equals(servletPath)) {
            int index = Integer.parseInt(req.getParameter("index"));
            if (index >= 0 && index < students.size()) {
                students.remove(index);
            }
            resp.sendRedirect("studentList.jsp");
        }
    }
}
