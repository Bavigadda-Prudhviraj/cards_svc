package org.prudhviraj.cards_svc;

import org.prudhviraj.cards_svc.repository.CardsRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

/**
 * Runs one harmless lookup while the service starts. The first database query is slow,
 * and without this the first customer request can exceed the gateway's 4 second limit.
 */
@Component
public class WarmUp implements ApplicationRunner {

    private final CardsRepository cardsRepository;

    public WarmUp(CardsRepository cardsRepository) {
        this.cardsRepository = cardsRepository;
    }

    @Override
    public void run(ApplicationArguments args) {
        cardsRepository.findByMobileNumber("0");
    }
}
