package Controller;

import Model.Student;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/delete")
public class DeleteStudentServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int index = Integer.parseInt(req.getParameter("index"));

        List<Student> students = StudentListServlet.getStudents(); // dùng danh sách từ StudentListServlet

        if (index >= 0 && index < students.size()) {
            students.remove(index);
        }

        resp.sendRedirect("studentList.jsp"); // quay lại danh sách
    }
}

