package org.prudhviraj.cards_svc.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@ToString
@Table( indexes = {
        @Index(name = "idx_card_number", columnList = "cardNumber"),
        @Index(name = "idx_mobile_number", columnList = "mobileNumber")
})
public class Cards extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cardId;

    @NotBlank(message = "Mobile number cannot be blank")
    @Pattern(regexp = "^[6-9]\\d{9}$", message = "Mobile number must be 10 digits")
    private String mobileNumber;

    @NotBlank(message = "Card number cannot be blank")
    @Column(unique = true, length = 16) // Ensuring card number uniqueness
    private String cardNumber;

    @NotBlank(message = "Card type cannot be blank")
    private String cardType;

    @NotBlank(message = "Status cannot be blank")
    @Pattern(regexp = "ACTIVE|BLOCKED|EXPIRED", message = "Status must be ACTIVE, BLOCKED, or EXPIRED")
    private String status; // ACTIVE, BLOCKED, EXPIRED

    private LocalDateTime issuedDate;

    @Min(value = 100, message = "CVV must be a 3-digit number")
    @Max(value = 999, message = "CVV must be a 3-digit number")
    @Column(length = 3)
    private int cvv;


    private LocalDate expiryDate;

    private LocalDateTime lastUsedDate;

    @Positive(message = "Total limit must be greater than 0")
    private double totalLimit;

    private double amountUsed;

    private double availableAmount;

    private LocalDate lastPaymentDueDate; // 5th of the next month

    private double monthlySpentAmount; // Tracks spending for the billing cycle

    private LocalDate billingDate; // 22nd of every month

    @PrePersist
    public void setDefaultBillingDate() {
        this.billingDate = getNextBillingDate();
        this.lastPaymentDueDate = this.billingDate.plusMonths(1).withDayOfMonth(5);
    }

    private LocalDate getNextBillingDate() {
        LocalDate today = LocalDate.now();
        LocalDate thisMonth22 = today.withDayOfMonth(22);
        return today.isBefore(thisMonth22) ? thisMonth22 : thisMonth22.plusMonths(1);
    }
}
