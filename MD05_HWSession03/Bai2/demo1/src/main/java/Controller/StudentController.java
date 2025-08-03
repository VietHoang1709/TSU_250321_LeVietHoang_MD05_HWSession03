package Controller;
import Model.Student;
import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = "/studentForm.jsp")
public class StudentController extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Lấy dữ liệu từ form
        String name = request.getParameter("name");
        int age = Integer.parseInt(request.getParameter("age"));
        String address = request.getParameter("address");

        // Tạo đối tượng Student
        Student student = new Student(name, age, address);

        // Gửi đối tượng student đến trang xác nhận
        request.setAttribute("student", student);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/View/confirmation.jsp");
        dispatcher.forward(request, response);
    }

    // Nếu ai đó truy cập GET thì chuyển đến form
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("View/studentForm.jsp");
    }
}
