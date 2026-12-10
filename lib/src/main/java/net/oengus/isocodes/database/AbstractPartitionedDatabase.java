package net.oengus.isocodes.database;

import net.oengus.isocodes.translation.driver.ITranslationDriver;
import tools.jackson.databind.JsonNode;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public abstract class AbstractPartitionedDatabase<T> extends AbstractDatabase<T> {

    protected AbstractPartitionedDatabase(Path baseDirectory, ITranslationDriver translationDriver) {
        super(baseDirectory, translationDriver);
    }

    protected List<JsonNode> loadFromJSONFile(String fileName) {
        Path file = getDatabasesPath().resolve("iso_" + getISONumber()).resolve(fileName + ".json");

        if (!Files.isRegularFile(file)) {
            return List.of();
        }

        JsonNode root = readJson(file);
        List<JsonNode> rows = new ArrayList<>(root.size());

        for (JsonNode row : root) {
            rows.add(row);
        }

        return rows;
    }
}