package net.oengus.isocodes.database.subdivisions.impl;

import net.oengus.isocodes.database.AbstractPartitionedDatabase;
import net.oengus.isocodes.database.subdivisions.ISubdivisions;
import net.oengus.isocodes.database.subdivisions.Subdivision;
import net.oengus.isocodes.database.adapter.IDatabaseAdapter;
import net.oengus.isocodes.translation.driver.ITranslationDriver;
import tools.jackson.databind.JsonNode;

import java.util.LinkedHashMap;
import java.util.Map;

public class SubdivisionsPartitioned extends AbstractPartitionedDatabase<Subdivision> implements ISubdivisions {

    public SubdivisionsPartitioned(IDatabaseAdapter adapter, ITranslationDriver translationDriver) {
        super(adapter, translationDriver);
    }

    @Override
    public String getISONumber() {
        return "3166-2";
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
        int dashPosition = subdivisionCode.indexOf('-');

        if (dashPosition < 0) {
            return null;
        }

        String countryCode = subdivisionCode.substring(0, dashPosition);

        for (JsonNode row : loadFromJSONFile(countryCode)) {
            if (subdivisionCode.equals(textOrNull(row, "code"))) {
                return arrayToEntry(row);
            }
        }

        return null;
    }

    @Override
    public Map<String, Subdivision> getAllByCountryCode(String alpha2CountryCode) {
        Map<String, Subdivision> subdivisions = new LinkedHashMap<>();

        for (JsonNode row : loadFromJSONFile(alpha2CountryCode)) {
            Subdivision subdivision = arrayToEntry(row);
            subdivisions.put(subdivision.getCode(), subdivision);
        }

        return subdivisions;
    }
}
