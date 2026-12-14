public class mmai {
    public static double calculateMap(int systolic, int diastolic) {
        validatePressure(systolic, diastolic);
        return (systolic + 2.0 * diastolic) / 3.0;
    }

    public static String classifyPressure(int systolic, int diastolic) {
        validatePressure(systolic, diastolic);

        if (systolic >= 120 || diastolic >= 90) {
            return "High";
        }
        else if (systolic < 70 || diastolic < 40) {
            return "Low";
        }
        return "Normal";
    }

    private static void validatePressure(int systolic, int diastolic) {
        if (systolic < 70 || systolic > 250) {
            throw new IllegalArgumentException("Systolic must be between 70 and 250 mmHg.");
        }
        if (diastolic < 40 || diastolic > 150) {
            throw new IllegalArgumentException("Diastolic must be between 40 and 150 mmHg.");
        }
        if (systolic <= diastolic) {
            throw new IllegalArgumentException("Systolic must be greater than diastolic.");
        }
    }
}
