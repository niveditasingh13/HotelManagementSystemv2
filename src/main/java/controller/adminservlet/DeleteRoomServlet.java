//package controller.adminservlet;
//
//import jakarta.servlet.ServletException;
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.HttpServlet;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import service.IService.IRoomService;
//import service.ServiceImpl.RoomServiceImpl;
//
//import java.io.IOException;
//
//@WebServlet("/admin/delete-room")
//public class DeleteRoomServlet  extends HttpServlet {
//
//    private final IRoomService roomService =
//            new RoomServiceImpl();
//
//    @Override
//    protected void doGet(HttpServletRequest req,
//                         HttpServletResponse resp)
//            throws ServletException, IOException {
//
//        Long roomId =
//                Long.parseLong(
//                        req.getParameter("id"));
//
//        roomService.deleteRoom(roomId);
//
//        resp.sendRedirect(
//                req.getContextPath()
//                        + "/admin/dashboard");
//    }
//}
