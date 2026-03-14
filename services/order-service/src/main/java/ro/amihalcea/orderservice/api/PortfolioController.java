package ro.amihalcea.orderservice.api;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ro.amihalcea.orderservice.domain.Portfolio;
import ro.amihalcea.orderservice.repository.PortfolioRepository;
import ro.amihalcea.orderservice.service.PortfolioService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/portfolio")
public class PortfolioController {

    private final PortfolioRepository portfolioRepository;
    private final PortfolioService portfolioService;


    @PostMapping
    public Portfolio create() {
        return portfolioRepository.save(
                new Portfolio("test-user", 10000)
        );
    }

    @PostMapping("/{id}/buy")
    public void buy(
            @PathVariable("id") Long id,
            @RequestParam("amount") double amount
    ) {
        portfolioService.debit(id, amount);
    }
}