package net.oengus.isocodes.database.adapter;

import java.nio.file.Path;

public interface IDatabaseAdapter {

    Path getDatabaseFile(String isoNumber);

    Path getPartitionFile(String isoNumber, String fileName);

    Path getMessagesDirectory();
}
