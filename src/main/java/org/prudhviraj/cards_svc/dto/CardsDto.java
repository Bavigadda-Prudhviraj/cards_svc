package org.prudhviraj.cards_svc.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;

@Schema(name = "Cards", description = "Schema to hold Card information")
@Data
public class CardsDto {

    @NotEmpty(message = "Mobile Number cannot be null or empty")
    @Pattern(regexp = "^[6-9]\\d{9}$", message = "Mobile Number must be 10 digits")
    @Schema(description = "Mobile Number of Customer", example = "6302610681")
    private String mobileNumber;

    @NotEmpty(message = "Card Number cannot be null or empty")
    @Pattern(regexp = "^[0-9]{16}$", message = "Card Number must be 16 digits")
    @Schema(description = "Card Number of the customer", example = "1234567890123456")
    private String cardNumber;

    @Pattern(regexp = "Credit Card|Debit Card|Prepaid Card|Business Card|Rewards Card",
            message = "Card type must be one of the following: Credit Card, Debit Card, Prepaid Card, Business Card, Rewards Card")
    @Schema(description = "Type of the card", example = "Credit Card")
    private String cardType;


    @NotEmpty(message = "Status cannot be null or empty")
    @Pattern(regexp = "ACTIVE|BLOCKED|EXPIRED", message = "Status must be ACTIVE, BLOCKED, or EXPIRED")
    @Schema(description = "Current status of the card", example = "ACTIVE")
    private String status;


    private int cvv;


    @Schema(description = "Expiry date of the card", example = "2030-12-31")
    private LocalDate expiryDate;

    @Positive(message = "Total card limit should be greater than zero")
    @Schema(description = "Total amount limit available against a card", example = "100000")
    private double totalLimit;

    @PositiveOrZero(message = "Total amount used should be equal or greater than zero")
    @Schema(description = "Total amount used by a Customer", example = "1000")
    private double amountUsed;

    @PositiveOrZero(message = "Total available amount should be equal or greater than zero")
    @Schema(description = "Total available amount against a card", example = "90000")
    private double availableAmount;

    @Schema(description = "Billing date for the card", example = "2025-03-22")
    private LocalDate billingDate;

    @Schema(description = "Last payment due date for the card", example = "2025-04-05")
    private LocalDate lastPaymentDueDate;
}
