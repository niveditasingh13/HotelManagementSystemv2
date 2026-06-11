//package controller.customerservlet;
//
//import jakarta.servlet.ServletException;
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.HttpServlet;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import model.entity.Room;
//import service.IService.IRoomService;
//import service.ServiceImpl.RoomServiceImpl;
//
//import java.io.IOException;
//import java.util.List;
//import java.util.logging.Handler;
//
//@WebServlet("/customer/view-rooms")
//public class ViewRoomsServlet extends HttpServlet {
//
//    private final IRoomService roomService =
//            new RoomServiceImpl();
//
//    @Override
//    protected void doGet(HttpServletRequest req,
//                         HttpServletResponse resp)
//            throws ServletException, IOException {
//
//        List<Room> rooms =
//                roomService.getAllRooms();
//
//        req.setAttribute("rooms", rooms);
//
//        req.getRequestDispatcher(
//                        "/customer/view-rooms.jsp")
//                .forward(req, resp);
//    }
//}
