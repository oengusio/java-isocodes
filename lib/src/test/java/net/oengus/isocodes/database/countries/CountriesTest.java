package net.oengus.isocodes.database.countries;

import net.oengus.isocodes.database.adapter.impl.PhpISOCodesAdapter;
import net.oengus.isocodes.translation.driver.impl.DummyTranslationDriver;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class CountriesTest {

    private static final Path BASE_DIRECTORY = Path.of("src", "test", "resources", "fixture");

    private Countries countries;

    @BeforeEach
    void setUp() {
        countries = new Countries(new PhpISOCodesAdapter(BASE_DIRECTORY), new DummyTranslationDriver());
    }

    @Test
    void iteration() {
        int count = 0;

        for (Country ignored : countries) {
            count++;
        }

        assertEquals(3, count);
        assertEquals(3, countries.size());
        assertEquals(3, countries.toList().size());
    }

    @Test
    void getByAlpha2() {
        Country country = countries.getByAlpha2("UA");

        assertEquals("Ukraine", country.getName());
        assertEquals("Ukraine", country.getLocalName());
        assertEquals("UA", country.getAlpha2());
        assertEquals("UKR", country.getAlpha3());
        assertEquals("804", country.getNumericCode());
        assertEquals("🇺🇦", country.getFlag());
        assertNull(country.getOfficialName());
        assertNull(country.getCommonName());
    }

    @Test
    void getByAlpha2WithOptionalNames() {
        Country country = countries.getByAlpha2("NL");

        assertEquals("Netherlands (the)", country.getOfficialName());
        assertEquals("Holland", country.getCommonName()); // as a dutchie who does not live in said province, this is frustrating.
    }

    @Test
    void getByAlpha3() {
        assertEquals("Ukraine", countries.getByAlpha3("UKR").getName());
    }

    @Test
    void getByNumericCode() {
        assertEquals("Ukraine", countries.getByNumericCode("804").getName());
    }

    @Test
    void getByNumericCodeWithLeadingZeroes() {
        assertEquals("Australia", countries.getByNumericCode("036").getName());
    }

    @Test
    void getByUnknownCodeReturnsNull() {
        assertNull(countries.getByAlpha2("XX"));
        assertNull(countries.getByAlpha3("XXX"));
        assertNull(countries.getByNumericCode("000"));
    }
}
