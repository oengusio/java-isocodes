package net.oengus.isocodes;

import net.oengus.isocodes.database.countries.Countries;
import net.oengus.isocodes.database.currencies.Currencies;
import net.oengus.isocodes.database.historiccountries.HistoricCountries;
import net.oengus.isocodes.database.languages.ILanguages;
import net.oengus.isocodes.database.languages.impl.Languages;
import net.oengus.isocodes.database.languages.impl.LanguagesPartitioned;
import net.oengus.isocodes.database.scripts.Scripts;
import net.oengus.isocodes.database.subdivisions.ISubdivisions;
import net.oengus.isocodes.database.subdivisions.impl.Subdivisions;
import net.oengus.isocodes.database.subdivisions.impl.SubdivisionsPartitioned;
import net.oengus.isocodes.translation.driver.ITranslationDriver;
import net.oengus.isocodes.translation.driver.impl.DummyTranslationDriver;

import java.nio.file.Path;

public class IsoCodesFactory {

    private final Path baseDirectory;
    private final ITranslationDriver translationDriver;

    public IsoCodesFactory(Path baseDirectory) {
        this(baseDirectory, new DummyTranslationDriver());
    }

    public IsoCodesFactory(Path baseDirectory, ITranslationDriver translationDriver) {
        this.baseDirectory = baseDirectory;
        this.translationDriver = translationDriver;
    }

    public Countries getCountries() {
        return new Countries(baseDirectory, translationDriver);
    }

    public ISubdivisions getSubdivisions() {
        return getSubdivisions(Optimisation.MEMORY);
    }

    public ISubdivisions getSubdivisions(Optimisation optimisation) {
        return switch (optimisation) {
            case MEMORY -> new SubdivisionsPartitioned(baseDirectory, translationDriver);
            case IO -> new Subdivisions(baseDirectory, translationDriver);
        };
    }

    public HistoricCountries getHistoricCountries() {
        return new HistoricCountries(baseDirectory, translationDriver);
    }

    public Scripts getScripts() {
        return new Scripts(baseDirectory, translationDriver);
    }

    public Currencies getCurrencies() {
        return new Currencies(baseDirectory, translationDriver);
    }

    public ILanguages getLanguages() {
        return getLanguages(Optimisation.MEMORY);
    }

    public ILanguages getLanguages(Optimisation optimisation) {
        return switch (optimisation) {
            case MEMORY -> new LanguagesPartitioned(baseDirectory, translationDriver);
            case IO -> new Languages(baseDirectory, translationDriver);
        };
    }
}
