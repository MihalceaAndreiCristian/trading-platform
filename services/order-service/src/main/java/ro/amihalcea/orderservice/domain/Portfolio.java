package ro.amihalcea.orderservice.domain;


import jakarta.persistence.*;
import lombok.Getter;

@Entity
@Table(name = "portfolios")
@Getter
public class Portfolio {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String owner;

    private double cashBalance;

    @Version // used for Optimistic Lock
    private Long version;

    public Portfolio() {}

    public Portfolio(String owner, double cashBalance) {
        this.owner = owner;
        this.cashBalance = cashBalance;
    }

    public void debit(double amount) {
        if (cashBalance < amount) {
            throw new IllegalStateException("Not enough balance");
        }
        cashBalance -= amount;
    }

    public void credit(double amount) {
        cashBalance += amount;
    }


}