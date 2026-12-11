package net.oengus.isocodes.database.countries;

import net.oengus.isocodes.database.adapter.IDatabaseAdapter;
import net.oengus.isocodes.database.AbstractNotPartitionedDatabase;
import net.oengus.isocodes.translation.driver.ITranslationDriver;
import tools.jackson.databind.JsonNode;

import java.util.List;
import java.util.Map;

public class Countries extends AbstractNotPartitionedDatabase<Country> {

    public Countries(IDatabaseAdapter adapter, ITranslationDriver translationDriver) {
        super(adapter, translationDriver);
    }

    @Override
    public String getISONumber() {
        return "3166-1";
    }

    @Override
    protected Map<String, List<IndexStep>> getIndexDefinition() {
        return Map.of(
            "alpha_2", List.of(new IndexStep.Field("alpha_2")),
            "alpha_3", List.of(new IndexStep.Field("alpha_3")),
            "numeric", List.of(new IndexStep.Field("numeric"))
        );
    }

    @Override
    protected Country arrayToEntry(JsonNode entry) {
        return new Country(
            translationDriver,
            entry.get("name").asString(),
            entry.get("alpha_2").asString(),
            entry.get("alpha_3").asString(),
            entry.get("numeric").asString(),
            entry.get("flag").asString(),
            textOrNull(entry, "official_name"),
            textOrNull(entry, "common_name")
        );
    }

    public Country getByAlpha2(String alpha2) {
        return findOne("alpha_2", alpha2);
    }

    public Country getByAlpha3(String alpha3) {
        return findOne("alpha_3", alpha3);
    }

    public Country getByNumericCode(String numericCode) {
        return findOne("numeric", numericCode);
    }
}
