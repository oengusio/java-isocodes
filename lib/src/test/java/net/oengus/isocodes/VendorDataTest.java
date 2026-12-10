package net.oengus.isocodes;

import net.oengus.isocodes.database.countries.Country;
import net.oengus.isocodes.database.subdivisions.Subdivision;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIf;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@EnabledIf("vendorDataPresent")
class VendorDataTest {

    private static final Path BASE_DIRECTORY = Path.of("..", "tmp", "vendor", "sokil", "php-isocodes-db-i18n");

    private static IsoCodesFactory factory;

    static boolean vendorDataPresent() {
        return Files.isDirectory(BASE_DIRECTORY.resolve("databases"));
    }

    @BeforeAll
    static void setUp() {
        factory = new IsoCodesFactory(BASE_DIRECTORY);
    }

    @Test
    void countries() {
        Country country = factory.getCountries().getByAlpha2("UA");

        assertEquals("Ukraine", country.getName());
        assertEquals("UKR", country.getAlpha3());
        assertEquals("804", country.getNumericCode());
        assertEquals("🇺🇦", country.getFlag());
        assertTrue(factory.getCountries().size() > 200);
    }

    @Test
    void currencies() {
        assertEquals("203", factory.getCurrencies().getByLetterCode("CZK").getNumericCode());
    }

    @Test
    void historicCountries() {
        assertEquals("1997-07-14", factory.getHistoricCountries().getByAlpha4("ZRCD").getWithdrawalDate());
    }

    @Test
    void scripts() {
        assertEquals("215", factory.getScripts().getByAlpha4("Latn").getNumericCode());
    }

    @Test
    void languages() {
        assertEquals("ukr", factory.getLanguages().getByAlpha2("uk").getAlpha3());
        assertEquals("ukr", factory.getLanguages(Optimisation.IO).getByAlpha2("uk").getAlpha3());
    }

    @Test
    void subdivisions() {
        Subdivision partitioned = factory.getSubdivisions().getByCode("UA-43");

        assertEquals("Republic", partitioned.getType());

        Subdivision full = factory.getSubdivisions(Optimisation.IO).getByCode("UA-43");

        assertEquals("Republic", full.getType());
    }
}