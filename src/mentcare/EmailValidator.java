package mentcare;

import java.util.regex.Pattern;

public class EmailValidator {
    private static final Pattern LOCAL_PART = Pattern.compile(
        "[A-Za-z0-9!#$%&'*+/=?^_`{|}~-]+(\\.[A-Za-z0-9!#$%&'*+/=?^_`{|}~-]+)*"
    );
    private static final Pattern DOMAIN_LABEL = Pattern.compile(
        "[A-Za-z0-9](?:[A-Za-z0-9-]{0,61}[A-Za-z0-9])?"
    );
    private static final Pattern TOP_LEVEL_DOMAIN = Pattern.compile("[A-Za-z]{2,63}");

    public boolean isValidEmail(String email) {
        if (email == null || email.isEmpty() || email.length() > 254) {
            return false;
        }
        if (email.matches(".*\\s+.*") || email.chars().filter(ch -> ch == '@').count() != 1) {
            return false;
        }

        String[] parts = email.split("@", -1);
        String local = parts[0];
        String domain = parts[1];

        if (local.isEmpty() || local.length() > 64 || !LOCAL_PART.matcher(local).matches()) {
            return false;
        }
        if (domain.isEmpty() || domain.length() > 253) {
            return false;
        }

        String[] labels = domain.split("\\.", -1);
        if (labels.length < 2) {
            return false;
        }
        for (String label : labels) {
            if (label.length() > 63 || !DOMAIN_LABEL.matcher(label).matches()) {
                return false;
            }
        }
        return TOP_LEVEL_DOMAIN.matcher(labels[labels.length - 1]).matches();
    }
}
