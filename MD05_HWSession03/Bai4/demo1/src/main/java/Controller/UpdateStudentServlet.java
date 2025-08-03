package Controller;
import Model.Student;
import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class UpdateStudentServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int index = Integer.parseInt(request.getParameter("index"));
        String name = request.getParameter("name");
        int age = Integer.parseInt(request.getParameter("age"));
        String address = request.getParameter("address");

        List<Student> students = StudentListServlet.getStudents();
        Student s = students.get(index);
        s.setName(name);
        s.setAge(age);
        s.setAddress(address);

        response.sendRedirect("list"); // Gọi lại StudentListServlet
    }
}
