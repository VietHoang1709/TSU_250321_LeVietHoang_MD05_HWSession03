package Controller;

import Model.Product;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
@WebServlet(urlPatterns = "/productList")
public class ProductController extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Tạo danh sách sản phẩm mẫu (giả lập dữ liệu)
        List<Product> productList = new ArrayList<>();
        productList.add(new Product(1, "Laptop", 1500.0, "Laptop cao cấp"));
        productList.add(new Product(2, "Smartphone", 800.0, "Điện thoại thông minh"));
        productList.add(new Product(3, "Tai nghe", 200.0, "Tai nghe không dây"));

        // Gửi danh sách sản phẩm qua view
        request.setAttribute("productList", productList);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/View/productList.jsp");
        dispatcher.forward(request, response);
    }
}
