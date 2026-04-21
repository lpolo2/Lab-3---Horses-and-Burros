package herd;

import java.io.*;
import java.util.*;

import static herd.StateStatistic.deserialize;
import static herd.StateStatistic.serialize;

/**
 * Lab 3 - Horses and Burros
 * <p>
 * This driver class contains the main method and loads the data from a CSV file,
 * displays its statistics, and serializes and deserializes StateStatistic objects.
 * </p>
 *
 * @author Lucas Polo
 * @version 1.0 (4/19/2026)
 */

public class Driver {

    public static void main(String[] args) {

        DataSet ds = new DataSet();

        // Loading statistics from CSV file, handling missing file with custom exception
        try {
            loadStatistics(ds, "data/herdManagement.csv", 3);
        } catch (StatisticDataNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
            System.out.println("Time: " + e.getTimestamp());
            return;
        }

        //Displaying stats from all states
        displayStatistics(ds);

        // Selecting a random state
        Random rand = new Random();
        ArrayList<Statistic> stats = ds.getStats();
        StateStatistic randomStat = (StateStatistic) stats.get(rand.nextInt(stats.size()));

        // Serializing
        serialize(randomStat, "stat.ser");

        // Deserializing
        StateStatistic loadedStat = deserialize("stat.ser");

        //Displaying the chosen state final stats
        System.out.println("\nDeserialized Output:");
        System.out.println("There are " + loadedStat.getNumBurros() +
                " burros and " + loadedStat.getNumHorses() +
                " horses in " + loadedStat.getState());
    }

    /**
     * Loads statistics from a CSV file into the given DataSet.
     *
     * @param ds the DataSet to populate
     * @param filename the name of the CSV file
     * @param headerRows the number of header rows to skip
     * @throws StatisticDataNotFoundException if the file cannot be found
     */
    public static void loadStatistics(DataSet ds, String filename, int headerRows)
            throws StatisticDataNotFoundException {

        BufferedReader br = null;

        try {
            br = new BufferedReader(new FileReader(filename));

            // Skipping header rows
            for (int i = 0; i < headerRows; i++) {
                br.readLine();
            }

            String line;

            while ((line = br.readLine()) != null) {
                String[] fields = line.split(",");

                State state = State.valueOf(fields[0]);

                long herdAreaBLM = Long.parseLong(fields[1]);
                long herdAreaOther = Long.parseLong(fields[2]);
                long herdMgmtBLM = Long.parseLong(fields[3]);
                long herdMgmtOther = Long.parseLong(fields[4]);
                long horses = Long.parseLong(fields[5]);
                long burros = Long.parseLong(fields[6]);

                StateStatistic stat = new StateStatistic(
                        state,
                        herdAreaBLM,
                        herdAreaOther,
                        herdMgmtBLM,
                        herdMgmtOther,
                        horses,
                        burros
                );

                ds.addStatistic(stat);
            }

        } catch (FileNotFoundException e) {
            throw new StatisticDataNotFoundException(filename);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Displays all StateStatistic entries in the given DataSet.
     *
     * @param ds the DataSet containing statistics to display
     */
    public static void displayStatistics(DataSet ds) {
        for (Statistic s : ds.getStats()) {
            StateStatistic stat = (StateStatistic) s;
            System.out.println("State: " + stat.getState()
                    + " Number of Horses: " + stat.getNumHorses()
                    + " Number of Burros: " + stat.getNumBurros());
        }
    }

}