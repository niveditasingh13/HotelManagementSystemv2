package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.entity.Customer;
import repository.IRepository.CustomerRepository;
import repository.RepositoryImpl.CustomerRepositoryImpl;

import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override()
    protected void doPost(HttpServletRequest req, HttpServletResponse res)  throws ServletException, IOException
    {

        String email = req.getParameter("email");
        String password = req.getParameter("password");

        System.out.println(email+"  "+password);

        // validate user
        CustomerRepository repository = new CustomerRepositoryImpl();
//        CustomerRepository repository =
//                new CustomerRepository() {
//                    @Override
//                    public Customer findByEmail(String email) {
//                        return null;
//                    }
//
//                    @Override
//                    public Customer save(Customer entity) {
//                        return null;
//                    }
//
//                    @Override
//                    public Customer update(Customer entity) {
//                        return null;
//                    }
//
//                    @Override
//                    public void delete(Long aLong) {
//
//                    }
//
//                    @Override
//                    public Optional<Customer> findById(Long aLong) {
//                        return Optional.empty();
//                    }
//
//                    @Override
//                    public List<Customer> findAll() {
//                        return List.of();
//                    }
//                };

        Customer user =
                repository.findByEmail(email);
        System.out.println(user);

        if(user != null &&
                user.getPassword().equals(password))
        {
            req.setAttribute(
                    "message",
                    "Login Successful");


            HttpSession session = req.getSession();

            session.setAttribute("loggedInUser", user);

            //session.setAttribute("role", user.getRole());
            session.setAttribute(
                    "role",
                    user.getRole());


            if("ADMIN".equalsIgnoreCase(
                    user.getRole()))
            {
                res.sendRedirect(
                        req.getContextPath()
                                + "/admin/dashboard");
            }
            else if("RECEPTIONIST".equalsIgnoreCase(
                    user.getRole()))
            {
                res.sendRedirect(
                        req.getContextPath()
                                + "/receptionist/dashboard");
            }
            else
            {
                res.sendRedirect(
                        req.getContextPath()
                                + "/customer/dashboard");
            }
            //res.sendRedirect("dashboard");
        }
        else
        {
            req.setAttribute(
                    "message",
                    "Invalid Credentials");

            req.getRequestDispatcher(
                            "/login.jsp")
                    .forward(req, res);
        }
    }
}
