package org.prudhviraj.cards_svc.service;

import jakarta.transaction.Transactional;
import org.prudhviraj.cards_svc.dto.CardsDto;

/**
 * Service interface for managing card-related operations.
 */
public interface ICardsService {

    /**
     * Scheduled method to update billing details for all cards.
     * This method is executed periodically to ensure that the billing dates and due dates are updated.
     */
    void updateBillingData();

    /**
     * Creates a new card for the customer based on their mobile number.
     * The generated card will have default settings, including limits and status.
     *
     * @param mobileNumber The mobile number of the customer for whom the card will be created.
     */
    void createCard(String mobileNumber);

    /**
     * Retrieves the card details associated with a given mobile number.
     *
     * @param mobileNumber The mobile number of the customer.
     * @return A {@link CardsDto} object containing the card details of the customer.
     * If no card is found, this method should return {@code null} or handle the case accordingly.
     */
    CardsDto fetchCard(String mobileNumber);

    /**
     * Updates the card details based on the provided {@link CardsDto} object.
     * This method allows modifying the existing card's details, such as limit, status, etc.
     *
     * @param cardsDto The DTO object containing updated card information.
     * @return {@code true} if the update was successful, otherwise {@code false}.
     */
    @Transactional
    boolean updateCard(CardsDto cardsDto);

    /**
     * Deletes a card associated with the given mobile number.
     * Once deleted, the card information is permanently removed from the system.
     *
     * @param mobileNumber The mobile number linked to the card to be deleted.
     * @return {@code true} if the deletion was successful, otherwise {@code false}.
     */
    boolean deleteCard(String mobileNumber);
}
