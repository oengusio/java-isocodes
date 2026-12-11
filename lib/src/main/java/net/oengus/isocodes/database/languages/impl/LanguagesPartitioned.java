package net.oengus.isocodes.database.languages.impl;

import net.oengus.isocodes.database.AbstractPartitionedDatabase;
import net.oengus.isocodes.database.languages.ILanguages;
import net.oengus.isocodes.database.languages.Language;
import net.oengus.isocodes.database.adapter.IDatabaseAdapter;
import net.oengus.isocodes.translation.driver.ITranslationDriver;
import tools.jackson.databind.JsonNode;

public class LanguagesPartitioned extends AbstractPartitionedDatabase<Language> implements ILanguages {

    public LanguagesPartitioned(IDatabaseAdapter adapter, ITranslationDriver translationDriver) {
        super(adapter, translationDriver);
    }

    @Override
    public String getISONumber() {
        return "639-3";
    }

    @Override
    protected Language arrayToEntry(JsonNode entry) {
        return new Language(
            translationDriver,
            entry.get("name").asString(),
            entry.get("alpha_3").asString(),
            Language.Scope.fromCode(entry.get("scope").asString()),
            Language.Type.fromCode(entry.get("type").asString()),
            textOrNull(entry, "inverted_name"),
            textOrNull(entry, "alpha_2")
        );
    }

    @Override
    public Language getByAlpha2(String alpha2) {
        for (JsonNode row : loadFromJSONFile("alpha2" + '/' + alpha2.charAt(0))) {
            if (alpha2.equals(textOrNull(row, "alpha_2"))) {
                return arrayToEntry(row);
            }
        }

        return null;
    }

    @Override
    public Language getByAlpha3(String alpha3) {
        for (JsonNode row : loadFromJSONFile("alpha3" + '/' + alpha3.substring(0, 2))) {
            if (alpha3.equals(textOrNull(row, "alpha_3"))) {
                return arrayToEntry(row);
            }
        }

        return null;
    }
}
