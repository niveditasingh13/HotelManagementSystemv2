package service.ServiceImpl;

import model.entity.Booking;
import model.entity.Payment;
import repository.IRepository.BookingRepository;
import repository.IRepository.PaymentRepository;
import repository.RepositoryImpl.BookingRepositoryImpl;
import repository.RepositoryImpl.PaymentRepositoryImpl;
import service.IService.IPaymentService;

import java.math.BigDecimal;
import java.time.LocalDate;

public class PaymentServiceImpl  implements IPaymentService {


    private final BookingRepository
            bookingRepository =
            new BookingRepositoryImpl();

    private final PaymentRepository
            paymentRepository =
            new PaymentRepositoryImpl();

    @Override
    public Payment processPayment(
            Long bookingId,
            BigDecimal amount) {

        Booking booking =
                bookingRepository.findById(
                                bookingId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Booking Not Found"));

        Payment payment =
                new Payment();

        payment.setBooking(
                booking);

        payment.setAmount(
                amount);

        payment.setPaymentDate(
                LocalDate.now());

        return paymentRepository.save(
                payment);
    }


}
