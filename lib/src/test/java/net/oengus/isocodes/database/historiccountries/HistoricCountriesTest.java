package net.oengus.isocodes.database.historiccountries;

import net.oengus.isocodes.database.adapter.impl.PhpISOCodesAdapter;
import net.oengus.isocodes.translation.driver.impl.DummyTranslationDriver;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class HistoricCountriesTest {

    private static final Path BASE_DIRECTORY = Path.of("src", "test", "resources", "fixture");

    private HistoricCountries historicCountries;

    @BeforeEach
    void setUp() {
        historicCountries = new HistoricCountries(new PhpISOCodesAdapter(BASE_DIRECTORY), new DummyTranslationDriver());
    }

    @Test
    void iteration() {
        int count = 0;

        for (Country ignored : historicCountries) {
            count++;
        }

        assertEquals(2, count);
        assertEquals(2, historicCountries.size());
    }

    @Test
    void getByAlpha4() {
        Country country = historicCountries.getByAlpha4("ZRCD");

        assertEquals("Zaire", country.getName());
        assertEquals("Zaire", country.getLocalName());
        assertEquals("ZRCD", country.getAlpha4());
        assertEquals("ZAR", country.getAlpha3());
        assertEquals("ZA", country.getAlpha2());
        assertEquals("1997-07-14", country.getWithdrawalDate());
        assertEquals("180", country.getNumericCode());
    }

    @Test
    void getByAlpha3() {
        assertEquals("Zaire", historicCountries.getByAlpha3("ZAR").getName());
    }

    @Test
    void getByAlpha2() {
        assertEquals("Zaire", historicCountries.getByAlpha2("ZA").getName());
    }

    @Test
    void getByNumericCode() {
        assertEquals("Zaire", historicCountries.getByNumericCode("180").getName());
    }

    @Test
    void countryWithoutNumericCode() {
        Country country = historicCountries.getByAlpha4("BQAQ");

        assertEquals("British Antarctic Territory", country.getName());
        assertNull(country.getNumericCode());
    }

    @Test
    void getByUnknownCodeReturnsNull() {
        assertNull(historicCountries.getByAlpha4("XXXX"));
        assertNull(historicCountries.getByAlpha3("XXX"));
        assertNull(historicCountries.getByAlpha2("XX"));
        assertNull(historicCountries.getByNumericCode("000"));
    }
}
