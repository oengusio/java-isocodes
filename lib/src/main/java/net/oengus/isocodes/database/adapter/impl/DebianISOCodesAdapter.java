package net.oengus.isocodes.database.adapter.impl;

import net.oengus.isocodes.database.adapter.IDatabaseAdapter;

import java.nio.file.Path;

public class DebianISOCodesAdapter implements IDatabaseAdapter {

    private static final String DATABASE_PATH = "json";
    private static final String MESSAGES_PATH = "locale";

    private final Path baseDirectory;

    public DebianISOCodesAdapter() {
        this(Path.of("/usr/share/iso-codes"));
    }

    public DebianISOCodesAdapter(Path baseDirectory) {
        this.baseDirectory = baseDirectory;
    }

    @Override
    public Path getDatabaseFile(String isoNumber) {
        return baseDirectory.resolve(DATABASE_PATH).resolve("iso_" + isoNumber + ".json");
    }

    @Override
    public Path getPartitionFile(String isoNumber, String fileName) {
        throw new UnsupportedOperationException("Not supported with this adapter");
    }

    @Override
    public Path getMessagesDirectory() {
        return baseDirectory.getParent().resolve(MESSAGES_PATH);
    }
}
