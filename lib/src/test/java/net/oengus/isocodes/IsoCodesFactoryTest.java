package net.oengus.isocodes;

import net.oengus.isocodes.database.countries.Countries;
import net.oengus.isocodes.database.currencies.Currencies;
import net.oengus.isocodes.database.historiccountries.HistoricCountries;
import net.oengus.isocodes.database.languages.impl.Languages;
import net.oengus.isocodes.database.languages.impl.LanguagesPartitioned;
import net.oengus.isocodes.database.scripts.Scripts;
import net.oengus.isocodes.database.subdivisions.impl.Subdivisions;
import net.oengus.isocodes.database.subdivisions.impl.SubdivisionsPartitioned;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;

class IsoCodesFactoryTest {

    private static final Path BASE_DIRECTORY = Path.of("src", "test", "resources", "fixture");

    private IsoCodesFactory factory;

    @BeforeEach
    void setUp() {
        factory = new IsoCodesFactory(BASE_DIRECTORY);
    }

    @Test
    void getCountries() {
        assertInstanceOf(Countries.class, factory.getCountries());
    }

    @Test
    void getHistoricCountries() {
        assertInstanceOf(HistoricCountries.class, factory.getHistoricCountries());
    }

    @Test
    void getScripts() {
        assertInstanceOf(Scripts.class, factory.getScripts());
    }

    @Test
    void getCurrencies() {
        assertInstanceOf(Currencies.class, factory.getCurrencies());
    }

    @Test
    void getSubdivisionsDefaultsToPartitioned() {
        assertInstanceOf(SubdivisionsPartitioned.class, factory.getSubdivisions());
    }

    @Test
    void getSubdivisionsByOptimisation() {
        assertInstanceOf(SubdivisionsPartitioned.class, factory.getSubdivisions(Optimisation.MEMORY));
        assertInstanceOf(Subdivisions.class, factory.getSubdivisions(Optimisation.IO));
    }

    @Test
    void getLanguagesDefaultsToPartitioned() {
        assertInstanceOf(LanguagesPartitioned.class, factory.getLanguages());
    }

    @Test
    void getLanguagesByOptimisation() {
        assertInstanceOf(LanguagesPartitioned.class, factory.getLanguages(Optimisation.MEMORY));
        assertInstanceOf(Languages.class, factory.getLanguages(Optimisation.IO));
    }
}
