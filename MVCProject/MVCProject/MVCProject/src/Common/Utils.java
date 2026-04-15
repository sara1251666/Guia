package Common;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Utils {

    public static boolean ValidateYear(String yearStr) {
        boolean result = false;
        if (yearStr.length() == 4) {
            Matcher m = Pattern.compile("^[0-9]{4}$").matcher(yearStr);
            result = m.matches();
        }
        return result;
    }

    public static boolean LicencePlateValidation(String plateNumber) {
        boolean result = false;
        if (plateNumber.length() == 8) {
            // Accept only 8 chars
            Matcher m = Pattern.compile("^[A-Z][A-Z]-[0-9][0-9]-[A-Z][A-Z]$").matcher(plateNumber);
            //Matcher m = Pattern.compile("^[A-Z]{2}-[0-9]{2}-[A-Z]{2}$").matcher(plateNumber);
            result = m.matches();
        }
        return result;
    }
}
