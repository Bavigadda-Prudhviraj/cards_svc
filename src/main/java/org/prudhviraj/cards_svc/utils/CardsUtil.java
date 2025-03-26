package org.prudhviraj.cards_svc.utils;

import org.prudhviraj.cards_svc.constants.CardsConstants;
import org.prudhviraj.cards_svc.entity.Cards;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Random;

public class CardsUtil {

    private static final Random RANDOM = new Random();

    public static Cards createNewCard(String mobileNumber) {
        Cards newCard = new Cards();
        long randomCardNumber = generateRandomCardNumber();
        int randomCVV = generateRandomCVV();
        LocalDate expiryDate = generateExpiryDate();

        newCard.setCardNumber(Long.toString(randomCardNumber));
        newCard.setMobileNumber(mobileNumber);
        newCard.setCardType(CardsConstants.CREDIT_CARD);
        newCard.setStatus("ACTIVE");
        newCard.setIssuedDate(LocalDateTime.now());
        newCard.setExpiryDate(expiryDate);
        newCard.setCvv(randomCVV);
        newCard.setTotalLimit(CardsConstants.NEW_CARD_LIMIT);
        newCard.setAmountUsed(0);
        newCard.setAvailableAmount(CardsConstants.NEW_CARD_LIMIT);
        newCard.setLastUsedDate(null);
        newCard.setBillingDate(getNextBillingDate());
        newCard.setLastPaymentDueDate(newCard.getBillingDate().plusMonths(1).withDayOfMonth(5));
        newCard.setMonthlySpentAmount(0);

        return newCard;
    }

    private static long generateRandomCardNumber() {
        return 1000000000000000L + (long) (RANDOM.nextDouble() * 900000000000000L);
    }

    private static int generateRandomCVV() {
        return 100 + RANDOM.nextInt(900);
    }

    private static LocalDate generateExpiryDate() {
        return LocalDate.now().plusYears(5); // Valid for 5 years from now
    }

    private static LocalDate getNextBillingDate() {
        LocalDate today = LocalDate.now();
        LocalDate thisMonth22 = today.withDayOfMonth(22);
        return today.isBefore(thisMonth22) ? thisMonth22 : thisMonth22.plusMonths(1);
    }
}

