package net.oengus.isocodes.database.languages.impl;

import net.oengus.isocodes.database.AbstractNotPartitionedDatabase;
import net.oengus.isocodes.database.languages.ILanguages;
import net.oengus.isocodes.database.languages.Language;
import net.oengus.isocodes.database.adapter.IDatabaseAdapter;
import net.oengus.isocodes.translation.driver.ITranslationDriver;
import tools.jackson.databind.JsonNode;

import java.util.List;
import java.util.Map;

public class Languages extends AbstractNotPartitionedDatabase<Language> implements ILanguages {

    public Languages(IDatabaseAdapter adapter, ITranslationDriver translationDriver) {
        super(adapter, translationDriver);
    }

    @Override
    public String getISONumber() {
        return "639-3";
    }

    @Override
    protected Map<String, List<IndexStep>> getIndexDefinition() {
        return Map.of(
            "alpha_2", List.of(new IndexStep.Field("alpha_2")),
            "alpha_3", List.of(new IndexStep.Field("alpha_3"))
        );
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
        return findOne("alpha_2", alpha2);
    }

    @Override
    public Language getByAlpha3(String alpha3) {
        return findOne("alpha_3", alpha3);
    }
}
