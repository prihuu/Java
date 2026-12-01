
package entity;

import jakarta.persistence.*;

@Entity
@Table(name = "transactions")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "from_currency")
    private Currency fromCurrency;

    @ManyToOne
    @JoinColumn(name = "to_currency")
    private Currency toCurrency;

    @Column(name = "amount")
    private double amount;

    @Column(name = "converted_amount")
    private double convertedAmount;

    // Required by JPA
    public Transaction() {
    }

    public Transaction(Currency fromCurrency, Currency toCurrency,
                       double amount, double convertedAmount) {
        this.fromCurrency = fromCurrency;
        this.toCurrency = toCurrency;
        this.amount = amount;
        this.convertedAmount = convertedAmount;
    }

    public Long getId() {
        return id;
    }

    public Currency getFromCurrency() {
        return fromCurrency;
    }

    public Currency getToCurrency() {
        return toCurrency;
    }

    public double getAmount() {
        return amount;
    }

    public double getConvertedAmount() {
        return convertedAmount;
    }
}
