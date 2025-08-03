package Controller;
import Model.Student;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = "/studentForm.jsp")
public class StudentController extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String ageStr = request.getParameter("age");
        String address = request.getParameter("address");

        boolean isValid = true;

        // Kiểm tra tên
        if (name == null || name.trim().isEmpty()) {
            request.setAttribute("nameError", "Tên không được để trống.");
            isValid = false;
        } else {
            request.setAttribute("name", name);
        }

        // Kiểm tra tuổi
        int age = 0;
        if (ageStr == null || ageStr.trim().isEmpty()) {
            request.setAttribute("ageError", "Tuổi không được để trống.");
            isValid = false;
        } else {
            try {
                age = Integer.parseInt(ageStr);
                if (age < 1 || age > 120) {
                    request.setAttribute("ageError", "Tuổi phải từ 1 đến 120.");
                    isValid = false;
                } else {
                    request.setAttribute("age", ageStr);
                }
            } catch (NumberFormatException e) {
                request.setAttribute("ageError", "Tuổi phải là số.");
                isValid = false;
            }
        }

        // Kiểm tra địa chỉ
        if (address == null || address.trim().isEmpty()) {
            request.setAttribute("addressError", "Địa chỉ không được để trống.");
            isValid = false;
        } else {
            request.setAttribute("address", address);
        }

        // Nếu hợp lệ thì tạo đối tượng Student và chuyển đến View hiển thị
        if (isValid) {
            Student student = new Student(name, age, address);
            request.setAttribute("student", student);
            request.getRequestDispatcher("/View/studentInfo.jsp").forward(request, response);
        } else {
            request.getRequestDispatcher("/View/studentForm.jsp").forward(request, response);
        }
    }

    // Truy cập GET sẽ chuyển đến form
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("View/studentForm.jsp");
    }
}
