package net.oengus.isocodes;

public enum Optimisation {
    /**
     * Database splits into partition files.
     * <p>
     * Fetching some entry will load only little part of database.
     * Loaded entries not stored statically.
     * <p>
     * This scenario may be useful when just few entries need
     * to be loaded, for example on web request when one entry fetched.
     * <p>
     * This may require a lot of file read operations.
     */
    MEMORY,
    /**
     * Entire database loaded into memory from single JSON file once.
     * <p>
     * All entries created and stored into RAM. Next read of save
     * entry will just return it without io operations with files and building objects.
     * <p>
     * This scenario may be useful for daemons to decrease file operations,
     * or when most entries will be fetched from database.
     * <p>
     * This may require a lot of RAM for storing all entries.
     */
    IO
}
