//package controller.adminservlet;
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
//
//@WebServlet("/admin/edit-room")
//public class EditRoomServlet extends HttpServlet {
//
//    private final IRoomService roomService = new RoomServiceImpl();
//
//    @Override
//    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
//            throws ServletException, IOException {
//
//        Long id = Long.parseLong(req.getParameter("id"));
//
//        Room room = roomService.getRoom(id);
//
//        req.setAttribute("room", room);
//
//        req.getRequestDispatcher("/admin/edit-room.jsp")
//                .forward(req, resp);
//    }
//    @Override
//    protected void doPost(HttpServletRequest req,
//                          HttpServletResponse resp)
//            throws ServletException, IOException {
//
//        Long roomId =
//                Long.parseLong(req.getParameter("roomId"));
//
//        Room room =
//                roomService.getRoom(roomId);
//
//        room.setRoomNumber(
//                req.getParameter("roomNumber"));
//
//        room.setRoomType(
//                req.getParameter("roomType"));
//
//        room.setPricePerNight(
//                Double.parseDouble(
//                        req.getParameter("pricePerNight")));
//
//        room.setStatus(
//                req.getParameter("status"));
//
//        roomService.updateRoom(room);
//
//        resp.sendRedirect(
//                req.getContextPath()
//                        + "/admin/dashboard");
//    }
//}
