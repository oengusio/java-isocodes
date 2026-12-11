package net.oengus.isocodes.database.currencies;

import net.oengus.isocodes.database.adapter.IDatabaseAdapter;
import net.oengus.isocodes.database.AbstractNotPartitionedDatabase;
import net.oengus.isocodes.translation.driver.ITranslationDriver;
import tools.jackson.databind.JsonNode;

import java.util.List;
import java.util.Map;

public class Currencies extends AbstractNotPartitionedDatabase<Currency> {

    public Currencies(IDatabaseAdapter adapter, ITranslationDriver translationDriver) {
        super(adapter, translationDriver);
    }

    @Override
    public String getISONumber() {
        return "4217";
    }

    @Override
    protected Map<String, List<IndexStep>> getIndexDefinition() {
        return Map.of(
            "alpha_3", List.of(new IndexStep.Field("alpha_3")),
            "numeric", List.of(new IndexStep.Field("numeric"))
        );
    }

    @Override
    protected Currency arrayToEntry(JsonNode entry) {
        return new Currency(
            translationDriver,
            entry.get("name").asString(),
            entry.get("alpha_3").asString(),
            entry.get("numeric").asString()
        );
    }

    public Currency getByLetterCode(String letterCode) {
        return findOne("alpha_3", letterCode);
    }

    public Currency getByNumericCode(String numericCode) {
        return findOne("numeric", numericCode);
    }
}
