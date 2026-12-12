package net.oengus.isocodes;

import net.oengus.isocodes.database.adapter.IDatabaseAdapter;
import net.oengus.isocodes.database.adapter.impl.PhpISOCodesAdapter;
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

    private final IDatabaseAdapter adapter;
    private final ITranslationDriver translationDriver;

    public IsoCodesFactory(Path baseDirectory) {
        this(new PhpISOCodesAdapter(baseDirectory), new DummyTranslationDriver());
    }

    public IsoCodesFactory(Path baseDirectory, ITranslationDriver translationDriver) {
        this(new PhpISOCodesAdapter(baseDirectory), translationDriver);
    }

    public IsoCodesFactory(IDatabaseAdapter adapter) {
        this(adapter, new DummyTranslationDriver());
    }

    public IsoCodesFactory(IDatabaseAdapter adapter, ITranslationDriver translationDriver) {
        this.adapter = adapter;
        this.translationDriver = translationDriver;
    }

    /**
     * ISO 3166-1
     *
     * @return Interface for ISO 3166-1 countries
     */
    public Countries getCountries() {
        return new Countries(adapter, translationDriver);
    }

    /**
     * ISO  3166-2
     * @return Subdivisions interface with memory optimization strategy
     */
    public ISubdivisions getSubdivisions() {
        return getSubdivisions(Optimisation.MEMORY);
    }

    /**
     * ISO 3166-2
     *
     * @param optimisation What optimization strategy to use
     * @return Subdivisions interface
     */
    public ISubdivisions getSubdivisions(Optimisation optimisation) {
        return switch (optimisation) {
            case MEMORY -> new SubdivisionsPartitioned(adapter, translationDriver);
            case IO -> new Subdivisions(adapter, translationDriver);
        };
    }

    /**
     * ISO 3166-3
     *
     * @return Interface for ISO 3166-3 countries
     */
    public HistoricCountries getHistoricCountries() {
        return new HistoricCountries(adapter, translationDriver);
    }

    /**
     * ISO 15924
     *
     * @return Interface for ISO 15924 scripts
     */
    public Scripts getScripts() {
        return new Scripts(adapter, translationDriver);
    }

    /**
     * ISO 4217
     *
     * @return Interface for ISO 4217 currencies
     */
    public Currencies getCurrencies() {
        return new Currencies(adapter, translationDriver);
    }

    /**
     * ISO 639-3
     *
     * @return Interface for ISO 639-3 languages with memory optimization strategy
     */
    public ILanguages getLanguages() {
        return getLanguages(Optimisation.MEMORY);
    }

    /**
     * ISO 639-3
     *
     * @param optimisation What optimization strategy to use
     * @return Interface for ISO 639-3 languages
     */
    public ILanguages getLanguages(Optimisation optimisation) {
        return switch (optimisation) {
            case MEMORY -> new LanguagesPartitioned(adapter, translationDriver);
            case IO -> new Languages(adapter, translationDriver);
        };
    }
}
