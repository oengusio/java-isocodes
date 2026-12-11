package net.oengus.isocodes.database;

import net.oengus.isocodes.database.adapter.IDatabaseAdapter;
import net.oengus.isocodes.translation.driver.ITranslationDriver;
import tools.jackson.databind.JsonNode;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public abstract class AbstractNotPartitionedDatabase<T> extends AbstractDatabase<T> {

    protected AbstractNotPartitionedDatabase(IDatabaseAdapter adapter, ITranslationDriver translationDriver) {
        super(adapter, translationDriver);
    }

    public sealed interface IndexStep {

        String value(JsonNode row);

        record Field(String name) implements IndexStep {

            @Override
            public String value(JsonNode row) {
                return textOrNull(row, name);
            }
        }

        record Prefix(String name, int length) implements IndexStep {

            @Override
            public String value(JsonNode row) {
                String value = textOrNull(row, name);

                if (value == null) {
                    return null;
                }

                return value.substring(0, Math.min(length, value.length()));
            }
        }
    }

    private Map<String, Object> indexes;

    protected Map<String, List<IndexStep>> getIndexDefinition() {
        return Map.of();
    }

    @SuppressWarnings("unchecked")
    protected T findOne(String indexName, String value) {
        return (T) getIndex(indexName).get(value);
    }

    @SuppressWarnings("unchecked")
    protected Map<String, T> findMany(String indexName, String value) {
        Object hit = getIndex(indexName).get(value);

        if (hit == null) {
            return Map.of();
        }

        return (Map<String, T>) hit;
    }

    private Map<String, Object> getIndex(String indexName) {
        Object index = getIndexes().get(indexName);

        if (index == null) {
            throw new IllegalArgumentException("Unknown index \"" + indexName + "\" in database \"" + getISONumber() + "\"");
        }

        return cast(index);
    }

    @SuppressWarnings("unchecked")
    private Map<String, Object> cast(Object index) {
        return (Map<String, Object>) index;
    }

    private Map<String, Object> getIndexes() {
        if (indexes == null) {
            indexes = buildIndexes();
        }

        return indexes;
    }

    private Map<String, Object> buildIndexes() {
        Map<String, List<IndexStep>> definition = getIndexDefinition();
        Map<String, Object> built = new HashMap<>();

        for (String indexName : definition.keySet()) {
            built.put(indexName, new HashMap<String, Object>());
        }

        for (JsonNode row : getClusterIndex()) {
            T entry = arrayToEntry(row);

            for (Map.Entry<String, List<IndexStep>> index : definition.entrySet()) {
                insert(cast(built.get(index.getKey())), index.getValue(), row, entry);
            }
        }

        return built;
    }

    @SuppressWarnings("unchecked")
    private void insert(Map<String, Object> index, List<IndexStep> steps, JsonNode row, T entry) {
        Map<String, Object> current = index;

        for (int i = 0; i < steps.size() - 1; i++) {
            String value = steps.get(i).value(row);

            if (value == null || value.isBlank()) {
                return;
            }

            current = (Map<String, Object>) current.computeIfAbsent(value, key -> new HashMap<String, Object>());
        }

        String leafValue = steps.get(steps.size() - 1).value(row);

        if (leafValue == null || leafValue.isBlank()) {
            return;
        }

        current.put(leafValue, entry);
    }
}
