package net.oengus.isocodes.database;

import net.oengus.isocodes.database.adapter.IDatabaseAdapter;
import net.oengus.isocodes.translation.driver.ITranslationDriver;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

public abstract class AbstractDatabase<T> implements Iterable<T> {

    protected static final ObjectMapper MAPPER = new ObjectMapper();

    protected final IDatabaseAdapter adapter;
    protected final ITranslationDriver translationDriver;

    private List<JsonNode> clusterIndex;

    protected AbstractDatabase(IDatabaseAdapter adapter, ITranslationDriver translationDriver) {
        Path databaseFile = adapter.getDatabaseFile(getISONumber());

        if (!Files.isDirectory(databaseFile.getParent())) {
            throw new IllegalArgumentException("Database directory " + databaseFile.getParent() + " does not exist");
        }

        this.adapter = adapter;
        this.translationDriver = translationDriver;

        translationDriver.configureDirectory(getISONumber(), adapter.getMessagesDirectory());
    }

    /**
     * @return ISO Standard Number
     */
    public abstract String getISONumber();

    protected abstract T arrayToEntry(JsonNode entry);

    protected List<JsonNode> getClusterIndex() {
        if (clusterIndex == null) {
            clusterIndex = loadClusterIndex();
        }

        return clusterIndex;
    }

    private List<JsonNode> loadClusterIndex() {
        JsonNode root = readJson(adapter.getDatabaseFile(getISONumber()));
        JsonNode rows = root.get(getISONumber());
        List<JsonNode> index = new ArrayList<>(rows.size());

        for (JsonNode row : rows) {
            index.add(row);
        }

        return index;
    }

    protected static JsonNode readJson(Path file) {
        return MAPPER.readTree(file);
    }

    protected static String textOrNull(JsonNode entry, String field) {
        JsonNode node = entry.get(field);

        if (node == null || node.isNull()) {
            return null;
        }

        return node.asString();
    }

    @Override
    public Iterator<T> iterator() {
        List<JsonNode> rows = getClusterIndex();

        return new Iterator<>() {
            private int position = 0;

            @Override
            public boolean hasNext() {
                return position < rows.size();
            }

            @Override
            public T next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }

                return arrayToEntry(rows.get(position++));
            }
        };
    }

    public int size() {
        return getClusterIndex().size();
    }

    /**
     * Builds array of entries.
     * Creates many entry objects in loop, use iterator instead.
     *
     * @return List representation of this database
     */
    public List<T> toList() {
        List<T> entries = new ArrayList<>(size());

        for (T entry : this) {
            entries.add(entry);
        }

        return entries;
    }
}
