//package controller.customerservlet;
//
//import jakarta.servlet.ServletException;
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.HttpServlet;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import jakarta.servlet.http.HttpSession;
//import model.dto.BookingRequestDTO;
//import model.entity.Customer;
//import service.ServiceImpl.BookingServiceImpl;
//
//import java.io.IOException;
//import java.time.LocalDate;
//
//@WebServlet("/customer/book-room")
//public class BookRoomServlet extends HttpServlet {
//
//    @Override
//    public void doGet(HttpServletRequest req, HttpServletResponse res) throws SecurityException, IOException, ServletException {
//        String roomId =
//                req.getParameter("id");
//
//        req.setAttribute(
//                "roomId",
//                roomId);
//
//        req.getRequestDispatcher(
//                        "/customer/book-room.jsp")
//                .forward(req, res);
//    }
//
//    @Override
//    protected void doPost(
//            HttpServletRequest req,
//            HttpServletResponse resp)
//            throws ServletException, IOException {
//
//        HttpSession session =
//                req.getSession();
//
//        Customer customer =
//                (Customer)
//                        session.getAttribute(
//                                "loggedInUser");
//
//        Long customerId =
//                customer.getCustomerId();
//
//        Long roomId =
//                Long.parseLong(
//                        req.getParameter(
//                                "roomId"));
//
//        LocalDate checkIn =
//                LocalDate.parse(
//                        req.getParameter(
//                                "checkIn"));
//
//        LocalDate checkOut =
//                LocalDate.parse(
//                        req.getParameter(
//                                "checkOut"));
//        BookingRequestDTO dto =
//                new BookingRequestDTO(
//                        customerId,
//                        roomId,
//                        checkIn,
//                        checkOut);
//
//        new BookingServiceImpl().createBooking(dto);
//
//        resp.sendRedirect(
//                req.getContextPath()
//                        + "/customer/my-bookings");
//    }
//}
