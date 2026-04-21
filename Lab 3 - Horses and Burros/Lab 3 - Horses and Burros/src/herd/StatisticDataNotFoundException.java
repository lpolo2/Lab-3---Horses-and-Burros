package herd;

import java.time.LocalDate;

/**
 * Custom exception thrown when a statistics data file can't be found.
 * <p>
 * This exception gets the name and date of the file that could not be located.
 * It is used to provide better error reporting
 * when attempting to load the stats from a CSV file.
 *
 * @author Lucas Polo
 * @version 1.0
 */
public class StatisticDataNotFoundException extends Exception {
    private String filename;
    private LocalDate timestamp;

    public StatisticDataNotFoundException(String filename) {
        super("Data file not found: " + filename);
        this.filename = filename;
        this.timestamp = LocalDate.now();
    }

    public String getFilename() {
        return filename;
    }

    public LocalDate getTimestamp() {
        return timestamp;
    }
}