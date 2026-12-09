public class Validators {

  /**
   * Returns whether {@code input} looks like an email address.
   */
  public static boolean isEmail(String input) {
    return input.matches("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}");
  }

  /**
   * Returns whether {@code input} is a phone number of the form {@code NNN-NNN-NNNN}.
   */
  public static boolean isPhoneNumber(String input) {
    return input.matches("\\d{3}-\\d{3}-\\d{4}");
  }

  /**
   * Returns whether {@code input} is a legal Java variable name.
   */
  public static boolean isJavaVariableName(String input) {
    return input.matches("[A-Za-z_$][A-Za-z0-9_$]*");
  }
}
