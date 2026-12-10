package net.oengus.isocodes.database.languages;

public interface ILanguages extends Iterable<Language> {

    Language getByAlpha2(String alpha2);

    Language getByAlpha3(String alpha3);

    int size();
}