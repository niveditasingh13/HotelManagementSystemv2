package controller.customercontroller;

import jakarta.servlet.http.HttpSession;
import model.dto.BookingRequestDTO;
import model.entity.Booking;
import model.entity.Customer;
import model.entity.Room;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import service.IService.IBookingService;
import service.IService.IRoomService;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/customer")
public class CustomerController {

    @Autowired
    private IRoomService roomService;

    @Autowired
    private IBookingService bookingService;

    @GetMapping("/dashboard")
    public String dashboard() {

        return "customer/customer-dashboard";
    }
    @GetMapping("/view-rooms")
    public String viewRooms(Model model) {

        List<Room> rooms =
                roomService.getAvailableRooms();

        model.addAttribute(
                "rooms",
                rooms);

        return "customer/view-rooms";
    }
    @GetMapping("/book-room")
    public String bookRoomForm(
            @RequestParam("id")
            Long roomId,
            Model model) {

        model.addAttribute(
                "roomId",
                roomId);

        return "customer/book-room";
    }
    @PostMapping("/book-room")
    public String bookRoom(
            @RequestParam("roomId") Long roomId,
            @RequestParam("checkIn") String checkIn,
            @RequestParam("checkOut") String checkOut,
            HttpSession session) {

        Customer customer =
                (Customer)
                        session.getAttribute(
                                "loggedInUser");

        BookingRequestDTO dto =
                new BookingRequestDTO(
                        customer.getCustomerId(),
                        roomId,
                        LocalDate.parse(checkIn),
                        LocalDate.parse(checkOut));

        bookingService.createBooking(dto);

        return "redirect:/customer/my-bookings";
    }

    @GetMapping("/my-bookings")
    public String myBookings(
            HttpSession session,
            Model model) {

        Customer customer =
                (Customer)
                        session.getAttribute(
                                "loggedInUser");

        List<Booking> bookings =
                bookingService
                        .getBookingsByCustomer(
                                customer.getCustomerId());

        model.addAttribute(
                "bookings",
                bookings);

        return "customer/my-bookings";
    }
}
