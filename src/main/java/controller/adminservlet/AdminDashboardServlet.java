package controller.adminservlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.entity.Room;
import service.IService.IRoomService;
import service.ServiceImpl.RoomServiceImpl;

import java.io.IOException;
import java.util.List;

@WebServlet("/admin/dashboard")
public class AdminDashboardServlet extends HttpServlet {

    @Override
    protected void doGet(
            HttpServletRequest req,
            HttpServletResponse resp)
            throws ServletException, IOException {

        IRoomService roomService=new RoomServiceImpl();
        List<Room> rooms = roomService.getAllRooms();

        req.setAttribute("rooms", rooms);

        req.getRequestDispatcher(
                        "/admin/admin-dashboard.jsp")
                .forward(req, resp);
    }
}
