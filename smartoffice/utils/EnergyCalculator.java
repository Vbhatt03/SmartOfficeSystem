package smartoffice.utils;

// Requirement #15: Wrapper Classes - Explicit use of Double
/**
 * Utility class for energy calculations and reports.
 * Demonstrates wrapper class usage (Double, Integer).
 */
public class EnergyCalculator {
    
    /**
     * Calculate total energy cost for given wattage and hours.
     * Requirement #15: Wrapper Classes - Using Double wrapper class explicitly
     * @param powerWatts Power in watts
     * @param hours Hours of operation
     * @param costPerKWh Cost per kilowatt-hour
     * @return Total cost as Double wrapper object
     */
    public static Double calculateEnergyCost(double powerWatts, double hours, double costPerKWh) {
        double energyKWh = (powerWatts / 1000.0) * hours;
        return Double.valueOf(energyKWh * costPerKWh);
    }
    
    /**
     * Calculate energy consumption in kWh.
     * Requirement #15: Wrapper Classes - Using Double wrapper class
     * @param powerWatts Power in watts
     * @param hours Hours of operation
     * @return Energy in kWh as Double wrapper
     */
    public static Double calculateEnergyKWh(double powerWatts, double hours) {
        return Double.valueOf((powerWatts / 1000.0) * hours);
    }
    
    /**
     * Calculate average power from multiple measurements.
     * Requirement #15: Wrapper Classes - Using Integer wrapper class
     * @param measurements Power measurements
     * @return Average as Integer wrapper
     */
    public static Integer calculateAveragePower(int... measurements) {
        if (measurements.length == 0) return Integer.valueOf(0);
        int sum = 0;
        for (int m : measurements) {
            sum += m;
        }
        return Integer.valueOf(sum / measurements.length);
    }
}
