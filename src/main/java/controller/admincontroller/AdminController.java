package controller.admincontroller;

import model.entity.Room;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import service.IService.IRoomService;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private IRoomService roomService;

    @GetMapping("/dashboard")
    public String dashboard(Model model)
    {
        List<Room> rooms =
                roomService.getAllRooms();

        model.addAttribute("rooms", rooms);

        return "admin/admin-dashboard";
    }
    @GetMapping("/add-room")
    public String addRoomForm()
    {
        return "admin/add-room";
    }
    @PostMapping("/add-room")
    public String addRoom(
            @ModelAttribute Room room,Model model)
    {
        try {

            roomService.addRoom(room);

            return "redirect:/admin/dashboard";

        } catch (RuntimeException e) {

            model.addAttribute(
                    "errorMessage",
                    e.getMessage());

            return "redirect:/admin/add-room";
        }

//        roomService.addRoom(room);
//        return "redirect:/admin/dashboard";
    }
    @GetMapping("/delete-room")
    public String deleteRoom(
            @RequestParam("id")
            Long roomId,Model model)
    {

        try {

            roomService.deleteRoom(roomId);

        } catch (Exception e) {

            model.addAttribute(
                    "error",
                    e.getMessage());

            return "error";
        }

        return "redirect:/admin/dashboard";
    }


    @GetMapping("/edit-room")
    public String editRoomForm(
            @RequestParam("id")
            Long id,
            Model model)
    {
        Room room =
                roomService.getRoom(id);

        model.addAttribute(
                "room",
                room);

        return "admin/edit-room";
    }
    @PostMapping("/edit-room")
    public String updateRoom(
            @ModelAttribute Room room)
    {
        roomService.updateRoom(room);

        return "redirect:/admin/dashboard";
    }
}
