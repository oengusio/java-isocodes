package net.oengus.isocodes;

import net.oengus.isocodes.database.adapter.impl.DebianIsoCodesAdapter;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIf;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@EnabledIf("debianPackagePresent")
class DebianPackageTest {

    private static final Path BASE_DIRECTORY = Path.of("/usr/share/iso-codes");

    private static IsoCodesFactory factory;

    static boolean debianPackagePresent() {
        return Files.isDirectory(BASE_DIRECTORY.resolve("json"));
    }

    @BeforeAll
    static void setUp() {
        factory = new IsoCodesFactory(new DebianIsoCodesAdapter());
    }

    @Test
    void countries() {
        assertEquals("Ukraine", factory.getCountries().getByAlpha2("UA").getName());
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
    void subdivisionsViaIo() {
        assertEquals("Republic", factory.getSubdivisions(Optimisation.IO).getByCode("UA-43").getType());
    }

    @Test
    void languagesViaIo() {
        assertEquals("ukr", factory.getLanguages(Optimisation.IO).getByAlpha2("uk").getAlpha3());
    }

    @Test
    void partitionedLookupsThrow() {
        assertThrows(UnsupportedOperationException.class, () -> factory.getSubdivisions().getByCode("UA-43"));
        assertThrows(UnsupportedOperationException.class, () -> factory.getLanguages().getByAlpha2("uk"));
    }
}
