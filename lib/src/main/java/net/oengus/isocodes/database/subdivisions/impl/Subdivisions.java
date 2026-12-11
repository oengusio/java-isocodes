package net.oengus.isocodes.database.subdivisions.impl;

import net.oengus.isocodes.database.AbstractNotPartitionedDatabase;
import net.oengus.isocodes.database.subdivisions.ISubdivisions;
import net.oengus.isocodes.database.subdivisions.Subdivision;
import net.oengus.isocodes.database.adapter.IDatabaseAdapter;
import net.oengus.isocodes.translation.driver.ITranslationDriver;
import tools.jackson.databind.JsonNode;

import java.util.List;
import java.util.Map;

public class Subdivisions extends AbstractNotPartitionedDatabase<Subdivision> implements ISubdivisions {

    public Subdivisions(IDatabaseAdapter adapter, ITranslationDriver translationDriver) {
        super(adapter, translationDriver);
    }

    @Override
    public String getISONumber() {
        return "3166-2";
    }

    @Override
    protected Map<String, List<IndexStep>> getIndexDefinition() {
        return Map.of(
            "code", List.of(new IndexStep.Field("code")),
            "country_code", List.of(new IndexStep.Prefix("code", 2), new IndexStep.Field("code"))
        );
    }

    @Override
    protected Subdivision arrayToEntry(JsonNode entry) {
        return new Subdivision(
            translationDriver,
            entry.get("name").asString(),
            entry.get("code").asString(),
            entry.get("type").asString(),
            textOrNull(entry, "parent")
        );
    }

    @Override
    public Subdivision getByCode(String subdivisionCode) {
        if (!subdivisionCode.contains("-")) {
            return null;
        }

        return findOne("code", subdivisionCode);
    }

    @Override
    public Map<String, Subdivision> getAllByCountryCode(String alpha2CountryCode) {
        return findMany("country_code", alpha2CountryCode);
    }
}
