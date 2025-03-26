package org.prudhviraj.cards_svc.mapper;

import org.prudhviraj.cards_svc.dto.CardsDto;
import org.prudhviraj.cards_svc.entity.Cards;

public class CardsMapper {

    public static CardsDto mapToCardsDto(Cards cards, CardsDto cardsDto) {
        cardsDto.setMobileNumber(cards.getMobileNumber());
        cardsDto.setCardNumber(cards.getCardNumber());
        cardsDto.setCardType(cards.getCardType());
        cardsDto.setStatus(cards.getStatus());
        cardsDto.setCvv(cards.getCvv());
        cardsDto.setExpiryDate(cards.getExpiryDate());
        cardsDto.setTotalLimit(cards.getTotalLimit());
        cardsDto.setAmountUsed(cards.getAmountUsed());
        cardsDto.setAvailableAmount(cards.getAvailableAmount());
        cardsDto.setBillingDate(cards.getBillingDate());
        cardsDto.setLastPaymentDueDate(cards.getLastPaymentDueDate());
        return cardsDto;
    }

    public static Cards mapToCards(CardsDto cardsDto, Cards existingCard) {
        if (cardsDto.getMobileNumber() != null) existingCard.setMobileNumber(cardsDto.getMobileNumber());
        if (cardsDto.getCardNumber() != null) existingCard.setCardNumber(cardsDto.getCardNumber());
        if (cardsDto.getCardType() != null) existingCard.setCardType(cardsDto.getCardType());
        if (cardsDto.getStatus() != null) existingCard.setStatus(cardsDto.getStatus());
        if (cardsDto.getCvv() > 0) existingCard.setCvv(cardsDto.getCvv()); // Only update if valid
        if (cardsDto.getExpiryDate() != null) existingCard.setExpiryDate(cardsDto.getExpiryDate());
        if (cardsDto.getTotalLimit() > 0) existingCard.setTotalLimit(cardsDto.getTotalLimit());
        if (cardsDto.getAmountUsed() >= 0) existingCard.setAmountUsed(cardsDto.getAmountUsed());
        if (cardsDto.getAvailableAmount() >= 0) existingCard.setAvailableAmount(cardsDto.getAvailableAmount());
        if (cardsDto.getBillingDate() != null) existingCard.setBillingDate(cardsDto.getBillingDate());
        if (cardsDto.getLastPaymentDueDate() != null) existingCard.setLastPaymentDueDate(cardsDto.getLastPaymentDueDate());

        return existingCard;
    }

}

