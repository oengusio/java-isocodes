package net.oengus.isocodes.database.scripts;

import net.oengus.isocodes.database.adapter.IDatabaseAdapter;
import net.oengus.isocodes.database.AbstractNotPartitionedDatabase;
import net.oengus.isocodes.translation.driver.ITranslationDriver;
import tools.jackson.databind.JsonNode;

import java.util.List;
import java.util.Map;

public class Scripts extends AbstractNotPartitionedDatabase<Script> {

    public Scripts(IDatabaseAdapter adapter, ITranslationDriver translationDriver) {
        super(adapter, translationDriver);
    }

    @Override
    public String getISONumber() {
        return "15924";
    }

    @Override
    protected Map<String, List<IndexStep>> getIndexDefinition() {
        return Map.of(
            "alpha_4", List.of(new IndexStep.Field("alpha_4")),
            "numeric", List.of(new IndexStep.Field("numeric"))
        );
    }

    @Override
    protected Script arrayToEntry(JsonNode entry) {
        return new Script(
            translationDriver,
            entry.get("name").asString(),
            entry.get("alpha_4").asString(),
            entry.get("numeric").asString()
        );
    }

    public Script getByAlpha4(String alpha4) {
        return findOne("alpha_4", alpha4);
    }

    public Script getByNumericCode(String numericCode) {
        return findOne("numeric", numericCode);
    }
}
