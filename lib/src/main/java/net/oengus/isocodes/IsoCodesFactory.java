package net.oengus.isocodes;

import net.oengus.isocodes.database.adapter.IDatabaseAdapter;
import net.oengus.isocodes.database.adapter.impl.PhpIsocodesAdapter;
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
        this(new PhpIsocodesAdapter(baseDirectory), new DummyTranslationDriver());
    }

    public IsoCodesFactory(Path baseDirectory, ITranslationDriver translationDriver) {
        this(new PhpIsocodesAdapter(baseDirectory), translationDriver);
    }

    public IsoCodesFactory(IDatabaseAdapter adapter) {
        this(adapter, new DummyTranslationDriver());
    }

    public IsoCodesFactory(IDatabaseAdapter adapter, ITranslationDriver translationDriver) {
        this.adapter = adapter;
        this.translationDriver = translationDriver;
    }

    public Countries getCountries() {
        return new Countries(adapter, translationDriver);
    }

    public ISubdivisions getSubdivisions() {
        return getSubdivisions(Optimisation.MEMORY);
    }

    public ISubdivisions getSubdivisions(Optimisation optimisation) {
        return switch (optimisation) {
            case MEMORY -> new SubdivisionsPartitioned(adapter, translationDriver);
            case IO -> new Subdivisions(adapter, translationDriver);
        };
    }

    public HistoricCountries getHistoricCountries() {
        return new HistoricCountries(adapter, translationDriver);
    }

    public Scripts getScripts() {
        return new Scripts(adapter, translationDriver);
    }

    public Currencies getCurrencies() {
        return new Currencies(adapter, translationDriver);
    }

    public ILanguages getLanguages() {
        return getLanguages(Optimisation.MEMORY);
    }

    public ILanguages getLanguages(Optimisation optimisation) {
        return switch (optimisation) {
            case MEMORY -> new LanguagesPartitioned(adapter, translationDriver);
            case IO -> new Languages(adapter, translationDriver);
        };
    }
}
