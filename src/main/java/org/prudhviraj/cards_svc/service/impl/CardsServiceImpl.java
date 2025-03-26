package org.prudhviraj.cards_svc.service.impl;

import lombok.AllArgsConstructor;
import org.prudhviraj.cards_svc.constants.CardsConstants;
import org.prudhviraj.cards_svc.dto.CardsDto;
import org.prudhviraj.cards_svc.entity.Cards;
import org.prudhviraj.cards_svc.exception.CardAlreadyExistsException;
import org.prudhviraj.cards_svc.exception.ResourceNotFoundException;
import org.prudhviraj.cards_svc.mapper.CardsMapper;
import org.prudhviraj.cards_svc.repository.CardsRepository;
import org.prudhviraj.cards_svc.service.ICardsService;
import org.prudhviraj.cards_svc.utils.CardsUtil;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

@AllArgsConstructor
@Service
public class CardsServiceImpl implements ICardsService {

    private final CardsRepository cardsRepository;

    @Override
    @Scheduled(cron = "0 0 0 22 * ?") // Runs at 00:00 on the 22nd of every month
    public void updateBillingData() {
        List<Cards> allCards = cardsRepository.findAll();

        for (Cards card : allCards) {
            // Set billing date (22nd of the current month)
            LocalDate billingDate = LocalDate.now().withDayOfMonth(22);
            card.setBillingDate(billingDate);

            // Set last payment due date (5th of next month)
            LocalDate lastPaymentDueDate = billingDate.plusMonths(1).withDayOfMonth(5);
            card.setLastPaymentDueDate(lastPaymentDueDate);

            // Reset the monthly spent amount (start fresh every cycle)
            card.setMonthlySpentAmount(card.getAmountUsed());

            // Save the updated card details
            cardsRepository.save(card);
        }

        System.out.println("Billing data and due dates updated successfully on 22nd of the month!");
    }

    /**
     * @param mobileNumber - Mobile Number of the Customer
     */
    @Override
    public void createCard(String mobileNumber) {
        cardsRepository.findByMobileNumber(mobileNumber).ifPresent(existingCard -> {
            throw new CardAlreadyExistsException("Card already exists for mobile number: " + mobileNumber);
        });
        cardsRepository.save(CardsUtil.createNewCard(mobileNumber));
    }

    /**
     * @param mobileNumber - Input mobile Number
     * @return Card Details based on a given mobileNumber
     */
    @Override
    public CardsDto fetchCard(String mobileNumber) {
        Cards card = cardsRepository.findByMobileNumber(mobileNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Card", "MobileNumber", mobileNumber));

        return CardsMapper.mapToCardsDto(card, new CardsDto());
    }


    /**
     * @param cardsDto - CardsDto Object
     * @return boolean indicating if the update of card details is successful or not
     */
    @Override
    public boolean updateCard(CardsDto cardsDto) {
        Cards cards = cardsRepository.findByCardNumber(cardsDto.getCardNumber())
                .orElseThrow(() -> new ResourceNotFoundException("Card", "CardNumber", cardsDto.getCardNumber()));

        Cards updatedCard = CardsMapper.mapToCards(cardsDto, cards);
        cardsRepository.save(updatedCard);
        return true;
    }


    /**
     * @param mobileNumber - Input Mobile Number
     * @return boolean indicating if the delete of card details is successful or not
     */
    @Override
    public boolean deleteCard(String mobileNumber) {
        Cards cards = cardsRepository.findByMobileNumber(mobileNumber).orElseThrow(
                () -> new ResourceNotFoundException("Card", "mobileNumber", mobileNumber)
        );
        cardsRepository.deleteById(cards.getCardId());
        return true;
    }


}
