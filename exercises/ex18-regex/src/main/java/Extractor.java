import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Extractor {

  private static final Pattern COURSE_CODE = Pattern.compile("[A-Z]{3}(\\d{3})[A-Z]\\d[A-Z]");

  private static final Pattern EMAIL =
          Pattern.compile("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}");

  private static final String MASK = "***";

  /**
   * Finds every course code appearing anywhere in {@code text}, in the order they
   * appear.
   */
  public static List<String> findCourseCodes(String text) {
    List<String> results = new ArrayList<>();
    Matcher matcher = COURSE_CODE.matcher(text);
    while (matcher.find()) {
      results.add(matcher.group());
    }
    return results;
  }

  /**
   * Finds just the three-digit number of every course code in {@code text}, in the
   * order they appear.
   */
  public static List<String> findCourseNumbers(String text) {
    List<String> results = new ArrayList<>();
    Matcher matcher = COURSE_CODE.matcher(text);
    while (matcher.find()) {
      results.add(matcher.group(1));
    }
    return results;
  }

  /**
   * Returns {@code text} with every email address replaced by {@code ***}.
   */
  public static String maskEmails(String text) {
    Matcher matcher = EMAIL.matcher(text);
    return matcher.replaceAll(MASK);
  }
}
