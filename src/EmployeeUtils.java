public class EmployeeUtils {
    static boolean validateID(String idStr) {
        return idStr.matches("\\d{5}");
    }
}
