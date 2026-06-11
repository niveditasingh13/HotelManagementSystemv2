//package controller.adminservlet;
//
//import jakarta.servlet.ServletException;
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.HttpServlet;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import model.entity.Room;
//import model.enums.RoomStatus;
//import model.enums.RoomType;
//import service.IService.IRoomService;
//import service.ServiceImpl.RoomServiceImpl;
//
//import java.io.IOException;
//import java.io.PrintWriter;
//
//@WebServlet("/admin/add-room")
//public class AddRoomServlet  extends HttpServlet {
//
//      private final IRoomService roomService =
//            new RoomServiceImpl();
//
//        @Override
//        protected void doGet(
//                HttpServletRequest req,
//                HttpServletResponse resp)
//            throws ServletException, IOException {
//
//            req.getRequestDispatcher(
//                            "/admin/add-room.jsp")
//                    .forward(req, resp);
//        }
//
//    @Override
//    protected void doPost(
//            HttpServletRequest req,
//            HttpServletResponse resp)
//            throws ServletException, IOException {
//
//        try {
//
//            String roomNumber =
//                    req.getParameter("roomNumber");
//
//            RoomType roomType =
//                    RoomType.valueOf(
//                            req.getParameter("roomType"));
//
//            Double pricePerNight =
//                    Double.parseDouble(
//                            req.getParameter(
//                                    "pricePerNight"));
//
//            RoomStatus status =
//                    RoomStatus.valueOf(
//                            req.getParameter(
//                                    "status"));
//
//            Room room = new Room();
//
//            room.setRoomNumber(roomNumber);
//            room.setPricePerNight(pricePerNight);
////            room.setRoomType(String.valueOf(roomType));
////            room.setStatus(String.valueOf(status));
//            // FIX HERE
//            room.setRoomType(roomType.name());
//            room.setStatus(status.name());
//            roomService.addRoom(room);
//
//            resp.sendRedirect(
//                    req.getContextPath()
//                            + "/admin/dashboard");
//
//        }
//        catch (Exception e) {
//
//            req.setAttribute(
//                    "error",
//                    e.getMessage());
//
//            req.getRequestDispatcher(
//                            "/admin/add-room.jsp")
//                    .forward(req, resp);
//        }
//
//
//
//    }
//
//}
