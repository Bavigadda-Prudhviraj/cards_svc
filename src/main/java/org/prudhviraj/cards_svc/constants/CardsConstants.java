package org.prudhviraj.cards_svc.constants;

public final class CardsConstants {

    private CardsConstants() {
        // restrict instantiation
    }

    public static final String CREDIT_CARD = "Credit Card";
    public static final String DEBIT_CARD = "Debit Card";
    public static final String PREPAID_CARD = "Prepaid Card";
    public static final String BUSINESS_CARD = "Business Card";
    public static final String REWARDS_CARD = "Rewards Card";

    public static final int NEW_CARD_LIMIT = 1_00_000;
    public static final int MAX_CREDIT_LIMIT = 10_00_000;
    public static final int MIN_CREDIT_LIMIT = 10_000;

    public static final String STATUS_201 = "201";
    public static final String MESSAGE_201 = "Card created successfully";

    public static final String STATUS_200 = "200";
    public static final String MESSAGE_200 = "Request processed successfully";

    public static final String STATUS_404 = "404";
    public static final String MESSAGE_404 = "Card not found";

    public static final String STATUS_409 = "409";
    public static final String MESSAGE_409 = "Card already exists";

    public static final String STATUS_417 = "417";
    public static final String MESSAGE_417_UPDATE = "Update operation failed. Please try again or contact Dev team";
    public static final String MESSAGE_417_DELETE = "Delete operation failed. Please try again or contact Dev team";

    public static final String STATUS_500 = "500";
    public static final String MESSAGE_500 = "An internal error occurred. Please try again later.";

    public static final String INVALID_CARD_NUMBER = "Invalid card number. It must be 16 digits.";
    public static final String INVALID_EXPIRY_DATE = "Invalid expiry date format. Use MM/YY.";
    public static final String INVALID_CVV = "Invalid CVV. It must be a 3-digit number.";

}

