package model.dto;

import java.math.BigDecimal;

public record PaymentDTO(
        Long bookingId,
        BigDecimal amount
) {
}