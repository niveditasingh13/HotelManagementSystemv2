package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.entity.Customer;
import repository.IRepository.CustomerRepository;
import repository.RepositoryImpl.CustomerRepositoryImpl;

import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws ServletException, IOException {
    String name = req.getParameter("name");

    String email = req.getParameter("email");

    String password = req.getParameter("password");

    CustomerRepository repository =
            new CustomerRepositoryImpl();

    // Check if email already exists
    Customer existing =
            repository.findByEmail(email);

        if (existing != null) {

        req.setAttribute(
                "message",
                "Email already registered");

        req.getRequestDispatcher(
                        "/register.jsp")
                .forward(req, resp);

        return;
    }
    Customer customer =
            new Customer();

        customer.setName(name);
        customer.setEmail(email);
        customer.setPassword(password);
        String role = req.getParameter("role");

        customer.setRole(role);
        repository.save(customer);

        req.setAttribute(
                "message",
                "Registration Successful");

        req.getRequestDispatcher(
                "/login.jsp")
                .forward(req, resp);
}
}

