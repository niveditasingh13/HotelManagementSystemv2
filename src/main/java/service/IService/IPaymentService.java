package service.IService;

import model.entity.Payment;

import java.math.BigDecimal;

public interface IPaymentService {

    Payment processPayment(
            Long bookingId,
            BigDecimal amount);
}
