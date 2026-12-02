package com.wasp.payment.domain.valueobject;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Currency;

import static org.junit.jupiter.api.Assertions.*;

class MoneyTest {

    private static final Currency GBP = Currency.getInstance("GBP");
    private static final Currency EUR = Currency.getInstance("EUR");

    @Test
    void shouldCreateMoneyWithValidAmountAndCurrency() {
        Money money = Money.of("10.50", "GBP");

        assertEquals(new BigDecimal("10.50"), money.amount());
        assertEquals(GBP, money.currency());
    }

    @Test
    void shouldAddMoneyWithSameCurrency() {
        Money first = Money.of("10.50", "GBP");
        Money second = Money.of("5.25", "GBP");

        Money result = first.add(second);

        assertEquals(new BigDecimal("15.75"), result.amount());
        assertEquals(GBP, result.currency());
    }

    @Test
    void shouldSubtractMoneyWithSameCurrency() {
        Money first = Money.of("20.00", "GBP");
        Money second = Money.of("5.00", "GBP");

        Money result = first.subtract(second);

        assertEquals(new BigDecimal("15.00"), result.amount());
    }

    @Test
    void shouldRejectNegativeAmount() {
        assertThrows(
                IllegalArgumentException.class,
                () -> Money.of("-10.00", "GBP")
        );
    }

    @Test
    void shouldRejectDifferentCurrenciesWhenAdding() {
        Money gbp = Money.of("10.00", "GBP");
        Money eur = Money.of("5.00", "EUR");

        assertThrows(
                IllegalArgumentException.class,
                () -> gbp.add(eur)
        );
    }

    @Test
    void shouldRejectDifferentCurrenciesWhenSubtracting() {
        Money gbp = Money.of("10.00", "GBP");
        Money eur = Money.of("5.00", "EUR");

        assertThrows(
                IllegalArgumentException.class,
                () -> gbp.subtract(eur)
        );
    }

    @Test
    void shouldRejectSubtractionResultingInNegativeAmount() {
        Money first = Money.of("5.00", "GBP");
        Money second = Money.of("10.00", "GBP");

        assertThrows(
                IllegalArgumentException.class,
                () -> first.subtract(second)
        );
    }

    @Test
    void shouldRejectAmountWithExcessiveDecimalPlaces() {
        assertThrows(
                ArithmeticException.class,
                () -> Money.of("10.999", "GBP")
        );
    }

    @Test
    void shouldSupportCurrenciesWithoutFractionDigits() {
        Money yen = Money.of("1000", "JPY");

        assertEquals(new BigDecimal("1000"), yen.amount());
        assertEquals(Currency.getInstance("JPY"), yen.currency());
    }

    @Test
    void shouldRejectNullAmount() {
        assertThrows(
                NullPointerException.class,
                () -> new Money(null, GBP)
        );
    }

    @Test
    void shouldRejectNullCurrency() {
        assertThrows(
                NullPointerException.class,
                () -> new Money(BigDecimal.TEN, null)
        );
    }
}
