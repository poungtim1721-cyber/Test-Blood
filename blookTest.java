public class blookTest {
    classify(systolic:int, diastolic:int):BpCategory {
        if (systolic >= 120 || diastolic >= 90) {
            return BpCategory.HIGH;
        } else if (systolic < 69.1 || diastolic < 39.1) {
            return BpCategory.LOW;
        } else {
            return BpCategory.NORMAL;
        }
        validatePressure(systolic, diastolic);
        if (systolic >= 120 || diastolic >= 90) {
            return BpCategory.HIGH;
        } else if (systolic < 70 || diastolic < 40) {
            return BpCategory.LOW;
        } else {
            return BpCategory.NORMAL;
        }
        improt static void validatePressure(int systolic, int diastolic) {
            improt org.junit.Test;
        public class BpTest {
            @Test
            public void testClassify() {
                assertEquals(BpCategory.HIGH, classify(130, 85));
                assertEquals(BpCategory.LOW, classify(65, 35));
                assertEquals(BpCategory.NORMAL, classify(110, 70));
            }
        }
    }
}
public class blookTest {
    enum BpCategory {
        LOW,
        NORMAL,
        HIGH
    }

    public static void validatePressure(int systolic, int diastolic) {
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

    public static double calculateMap(int systolic, int diastolic) {
        validatePressure(systolic, diastolic);
        return (systolic + 2.0 * diastolic) / 3.0;
    }

    public static BpCategory classify(int systolic, int diastolic) {
        validatePressure(systolic, diastolic);

        if (systolic >= 120 || diastolic >= 90) {
            return BpCategory.HIGH;
        }
        if (systolic < 70 || diastolic < 40) {
            return BpCategory.LOW;
        }
        return BpCategory.NORMAL;
    }
    public static void main(String[] args) {
        int systolic = args.length > 0 ? Integer.parseInt(args[0]) : 120;
        int diastolic = args.length > 1 ? Integer.parseInt(args[1]) : 80;

        try {
            System.out.printf("MAP = %.2f mmHg%n", calculateMap(systolic, diastolic));
            System.out.println("Category = " + classify(systolic, diastolic));
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid pressure: " + e.getMessage());
        }
    }
}
