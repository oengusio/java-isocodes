package net.oengus.isocodes.database.adapter.impl;

import net.oengus.isocodes.database.adapter.IDatabaseAdapter;

import java.nio.file.Path;

public class PhpISOCodesAdapter implements IDatabaseAdapter {

    private static final String DATABASE_PATH = "databases";
    private static final String MESSAGES_PATH = "messages";

    private final Path baseDirectory;

    public PhpISOCodesAdapter(Path baseDirectory) {
        this.baseDirectory = baseDirectory;
    }

    @Override
    public Path getDatabaseFile(String isoNumber) {
        return baseDirectory.resolve(DATABASE_PATH).resolve("iso_" + isoNumber + ".json");
    }

    @Override
    public Path getPartitionFile(String isoNumber, String fileName) {
        return baseDirectory.resolve(DATABASE_PATH).resolve("iso_" + isoNumber).resolve(fileName + ".json");
    }

    @Override
    public Path getMessagesDirectory() {
        return baseDirectory.resolve(MESSAGES_PATH);
    }
}
