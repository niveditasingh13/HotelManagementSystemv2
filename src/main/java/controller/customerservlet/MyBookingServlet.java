//package controller.customerservlet;
//
//import jakarta.servlet.ServletException;
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.HttpServlet;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import model.entity.Booking;
//import model.entity.Customer;
//import repository.IRepository.BookingRepository;
//import repository.RepositoryImpl.BookingRepositoryImpl;
//
//import java.io.IOException;
//import java.util.List;
//
//@WebServlet("/customer/my-bookings")
//public class MyBookingServlet  extends HttpServlet {
//
//    private final BookingRepository bookingRepository =
//            new BookingRepositoryImpl();
//
//    @Override
//    protected void doGet(
//            HttpServletRequest req,
//            HttpServletResponse resp)
//            throws ServletException, IOException {
//
//        Customer customer =
//                (Customer)
//                        req.getSession()
//                                .getAttribute(
//                                        "loggedInUser");
//
//        List<Booking> bookings =
//                bookingRepository
//                        .findByCustomerId(
//                                customer.getCustomerId());
//
//        req.setAttribute(
//                "bookings",
//                bookings);
//
//        req.getRequestDispatcher(
//                        "/customer/my-bookings.jsp")
//                .forward(req, resp);
//    }
//
//
//}
