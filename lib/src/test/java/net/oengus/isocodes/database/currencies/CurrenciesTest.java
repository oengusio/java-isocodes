package net.oengus.isocodes.database.currencies;

import net.oengus.isocodes.database.adapter.impl.PhpISOCodesAdapter;
import net.oengus.isocodes.translation.driver.impl.DummyTranslationDriver;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class CurrenciesTest {

    private static final Path BASE_DIRECTORY = Path.of("src", "test", "resources", "fixture");

    private Currencies currencies;

    @BeforeEach
    void setUp() {
        currencies = new Currencies(new PhpISOCodesAdapter(BASE_DIRECTORY), new DummyTranslationDriver());
    }

    @Test
    void iteration() {
        int count = 0;

        for (Currency ignored : currencies) {
            count++;
        }

        assertEquals(3, count);
        assertEquals(3, currencies.size());
    }

    @Test
    void getByLetterCode() {
        Currency currency = currencies.getByLetterCode("CZK");

        assertEquals("Czech Koruna", currency.getName());
        assertEquals("Czech Koruna", currency.getLocalName());
        assertEquals("CZK", currency.getLetterCode());
        assertEquals("203", currency.getNumericCode());
    }

    @Test
    void getByNumericCode() {
        assertEquals("Czech Koruna", currencies.getByNumericCode("203").getName());
    }

    @Test
    void getByNumericCodeWithLeadingZeroes() {
        assertEquals("Armenian Dram", currencies.getByNumericCode("051").getName());
    }

    @Test
    void getByUnknownCodeReturnsNull() {
        assertNull(currencies.getByLetterCode("XXX"));
        assertNull(currencies.getByNumericCode("000"));
    }
}
