package ro.amihalcea.orderservice.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import ro.amihalcea.orderservice.domain.Portfolio;
import ro.amihalcea.orderservice.repository.PortfolioRepository;

@Service
@RequiredArgsConstructor
public class PortfolioService {

    private final PortfolioRepository portfolioRepository;
//  pesimistic
//    @Transactional
//    public void debit(Long portfolioId, double amount) {
//
//        Portfolio portfolio = portfolioRepository
//                .findById(portfolioId)
//                .orElseThrow();
//
//        portfolio.debit(amount);
//    }

    // Optimistic
    public void debit(Long id, double amount) {

        int retries = 3;

        while (retries > 0) {
            try {
                doDebit(id, amount);
                return;
            } catch (ObjectOptimisticLockingFailureException e) {
                retries--;
            }
        }

        throw new RuntimeException("Too much contention");
    }

    @Transactional
    void doDebit(Long id, double amount) {
        Portfolio p = portfolioRepository.findById(id).orElseThrow();
        p.debit(amount);
    }
}