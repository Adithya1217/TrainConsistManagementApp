import java.util.regex.Matcher;
import java.util.regex.Pattern;
/**
 * ==========================================================
 * MAIN CLASS - TrainConsistManagementApp
 * ==========================================================
 * Use Case 11: Validate Train ID & Cargo Codes (Regex)
 *
 * @author Developer
 * @version 11.0
 */
public class TrainConsistManagementApp {
    public static boolean validateTrainId(String trainId) {
        Pattern pattern = Pattern.compile("TRN-\\d{4}");
        Matcher matcher = pattern.matcher(trainId);
        return matcher.matches();
    }
    public static boolean validateCargoCode(String cargoCode) {
        Pattern pattern = Pattern.compile("PET-[A-Z]{2}");
        Matcher matcher = pattern.matcher(cargoCode);
        return matcher.matches();
    }
    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println(" UC11 - Validate Train ID & Cargo Codes ");
        System.out.println("==============================================\n");
        String trainId = "TRN-1234";
        String cargoCode = "PET-AB";
        System.out.println("Train ID: " + trainId);
        System.out.println("Cargo Code: " + cargoCode);
        System.out.println("\nTrain ID Valid? " + validateTrainId(trainId));
        System.out.println("Cargo Code Valid? " + validateCargoCode(cargoCode));
        System.out.println("\nUC11 regex validation completed...");
    }
}
